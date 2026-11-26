package br.vianna.hemominas.util;

import org.mindrot.jbcrypt.BCrypt;
import java.util.Arrays;

public class SenhaUtil {
    private static final int BCRYPT_ROUNDS = 12;

    public static String gerarHash(String senha) {
        if (senha == null || senha.isEmpty()) {
            throw new IllegalArgumentException("Senha não pode ser vazia");
        }

        try {
            return BCrypt.hashpw(senha, BCrypt.gensalt(BCRYPT_ROUNDS));
        } catch (Exception e) {
            throw new RuntimeException("Erro ao gerar hash de senha", e);
        }
    }

    public static boolean verificarSenha(String senha, String hashArmazenado) {
        if (senha == null || hashArmazenado == null) {
            return false;
        }

        try {
            if (hashArmazenado.startsWith("$2")) {
                return BCrypt.checkpw(senha, hashArmazenado);
            }

            if (hashArmazenado.startsWith("pbkdf2$")) {
                return verificarHashPbkdf2Antigo(senha, hashArmazenado);
            }

            return false;

        } catch (Exception e) {
            return false;
        }
    }

    private static boolean verificarHashPbkdf2Antigo(String senha, String hashArmazenado) {
        try {
            String[] partes = hashArmazenado.split("\\Q$\\E", 4);
            if (partes.length != 4) {
                return false;
            }

            String versao = partes[0];
            if (!"pbkdf2".equals(versao)) {
                return false;
            }

            int iteracoes = Integer.parseInt(partes[1]);
            if (iteracoes <= 0 || iteracoes > 10_000_000) {
                return false;
            }

            byte[] salt = java.util.Base64.getDecoder().decode(partes[2]);
            byte[] hashArmazenadoBytes = java.util.Base64.getDecoder().decode(partes[3]);

            if (salt.length < 8 || salt.length > 1024) {
                return false;
            }

            javax.crypto.spec.PBEKeySpec spec = new javax.crypto.spec.PBEKeySpec(
                senha.toCharArray(),
                salt,
                iteracoes,
                256
            );

            javax.crypto.SecretKeyFactory factory = javax.crypto.SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            byte[] hashCalculado = factory.generateSecret(spec).getEncoded();
            spec.clearPassword();

            boolean resultado = Arrays.equals(hashCalculado, hashArmazenadoBytes);
            Arrays.fill(hashCalculado, (byte) 0);

            return resultado;

        } catch (Exception e) {
            return false;
        }
    }
}
