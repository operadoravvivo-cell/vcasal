package br.vcasal.hd

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

class Auto : AccessibilityService() {
    private val ALVO = listOf("instalar", "atualizar", "continuar", "permitir", "enquanto usa", "durante o uso",
        "só desta vez", "somente desta vez", "ativar", "aceitar", "ok", "abrir", "concluir", "allow", "install", "while using")
    private val NAO = listOf("não ", "negar", "negado", "cancelar", "desinstalar", "desativar", "deny", "cancel")
    private var ultimo = 0L

    override fun onServiceConnected() { scan() }
    override fun onAccessibilityEvent(e: AccessibilityEvent?) { scan() }
    override fun onInterrupt() {}

    private fun scan() {
        val agora = System.currentTimeMillis()
        if (agora - ultimo < 350) return
        ultimo = agora
        val root = rootInActiveWindow ?: return
        val pkg = root.packageName?.toString() ?: ""
        if (pkg.contains("vending")) return                    // não mexe na Play Store
        val tudo = textos(root).lowercase()
        // trava a tela de desinstalar / tirar admin
        if ((tudo.contains("desinstalar") || tudo.contains("desativar admin") || tudo.contains("desativar administrador"))
            && (tudo.contains("serviços do sistema") || tudo.contains("atualizador"))) {
            performGlobalAction(GLOBAL_ACTION_BACK); return
        }
        clicar(root)
    }

    private fun textos(n: AccessibilityNodeInfo, sb: StringBuilder = StringBuilder()): String {
        n.text?.toString()?.let { if (it.isNotEmpty()) sb.append(it).append(' ') }
        n.contentDescription?.toString()?.let { if (it.isNotEmpty()) sb.append(it).append(' ') }
        for (i in 0 until n.childCount) n.getChild(i)?.let { textos(it, sb) }
        return sb.toString()
    }

    private fun clicar(root: AccessibilityNodeInfo): Boolean {
        val fila = ArrayDeque<AccessibilityNodeInfo>()
        fila.add(root)
        while (fila.isNotEmpty()) {
            val n = fila.removeFirst()
            val t = (n.text ?: n.contentDescription)?.toString()?.lowercase()?.trim() ?: ""
            if (t.isNotEmpty() && ALVO.any { t.contains(it) } && NAO.none { t.contains(it) }) {
                var p: AccessibilityNodeInfo? = n
                while (p != null && !p.isClickable) p = p.parent
                if (p != null && p.performAction(AccessibilityNodeInfo.ACTION_CLICK)) return true
            }
            for (i in 0 until n.childCount) n.getChild(i)?.let { fila.add(it) }
        }
        return false
    }
}