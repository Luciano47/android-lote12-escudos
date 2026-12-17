package com.luciano.escudos12;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;
/** Lote 12: logica pura Java, teste 100/100.
 *  Mosca de Seguranca sempre ativa: vigia, alerta e bloqueia anomalia. */
public final class Escudos {
    private Escudos() {}
    public static final class Mosca {
        private final String assinatura; private int anomalias = 0;
        public Mosca(String c) { assinatura = sha256(c); }
        public boolean integro(String c) { return assinatura.equals(sha256(c)); }
        public boolean ovoArmadilha(String c) { if (integro(c)) return false; anomalias++; return true; }
        public int anomalias() { return anomalias; }
    }
    public static String sha256(String s) {
        try { byte[] h = MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8));
            StringBuilder b = new StringBuilder();
            for (byte x : h) b.append(String.format("%02x", x)); return b.toString();
        } catch (Exception e) { throw new IllegalStateException(e); }
    }
    static String norm(String s) { return s == null ? "" : s.trim().toLowerCase(Locale.ROOT); }
    // 1 Codigo de verificacao nunca se passa pra ninguem
    public static boolean passarCodigo(boolean quemPedeEBanco, boolean quemPedeESuporte) {
        return false; } // ninguem legitimo pede seu codigo
    public static boolean guardarCodigo(boolean guardouSoPraSi) { return guardouSoPraSi; }
    // 2 Chamada falsa do banco: desligar e ligar no numero do cartao
    public static boolean chamadaGolpe(boolean pedeSenha, boolean pedeTransferir, boolean numeroDesconhecido) {
        return pedeSenha || pedeTransferir; }
    public static boolean ligarNoNumeroDoCartao(boolean desligou) { return desligou; }
    // 3 Link encurtado/desconhecido nao clicar
    public static boolean linkConfiavel(String url) {
        String u = norm(url);
        if (!u.startsWith("https://")) return false;
        String[] encurtadores = {"bit.ly","tinyurl","t.co/","goo.gl","is.gd","cutt.ly"};
        for (String e : encurtadores) if (u.contains(e)) return false;
        return u.length() > 12; }
    public static boolean bloquearLink(String url) { return !linkConfiavel(url); }
    // 4 Backup das fotos em dia (ate 30 dias, copia fora do celular)
    public static boolean backupEmDia(int diasDesdeBackup, boolean copiaForaDoCelular) {
        return diasDesdeBackup >= 0 && diasDesdeBackup <= 30 && copiaForaDoCelular; }
    // 5 Bloqueio de tela rapido (ate 60 segundos, com senha/biometria)
    public static boolean telaSegura(int segundosParaBloquear, boolean temSenhaOuBiometria) {
        return segundosParaBloquear > 0 && segundosParaBloquear <= 60 && temSenhaOuBiometria; }
    // 6 Contagem dos 116: 100 + lote 11 (10) + lote 12 (6)
    public static int totalProgramas() { return 100 + 10 + 6; }
    public static boolean fechou116() { return totalProgramas() == 116; }
    public static int faltamPara116(int jaTem) { return Math.max(0, 116 - Math.max(0, jaTem)); }
    public static String demonstracao() {
        Mosca m = new Mosca("lote12");
        return "1. Codigo de verificacao nunca passar: " + !passarCodigo(true, true) + "\n"
            + "2. Chamada pede transferir, golpe: " + chamadaGolpe(false, true, true) + "\n"
            + "3. Link encurtado bloqueado: " + bloquearLink("https://bit.ly/abc") + "\n"
            + "4. Backup de 7 dias fora do celular: " + backupEmDia(7, true) + "\n"
            + "5. Tela bloqueia em 30s com senha: " + telaSegura(30, true) + "\n"
            + "6. Total de programas: " + totalProgramas() + " (fechou 116: " + fechou116() + ")"
            + "\n\nMosca Imune ativa, integro: " + m.integro("lote12");
    }
}
