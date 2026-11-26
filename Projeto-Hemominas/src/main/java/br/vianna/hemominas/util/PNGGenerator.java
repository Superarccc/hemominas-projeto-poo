package br.vianna.hemominas.util;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public class PNGGenerator {
    
    private static final Color COR_HEADER = new Color(220, 53, 69); // Vermelho Hemominas
    private static final Color COR_TEXTO_ESCURO = new Color(44, 62, 80); // Azul escuro
    private static final Color COR_TEXTO_CLARO = Color.WHITE;
    
    private static final int LARGURA = 800;
    private static final int ALTURA = 600;
    private static final int TAMANHO_BADGE = 100; 
    
    public static boolean gerarCartaoConquistas(String nomeDoador, String statusAptidao,
                                                 boolean conquistasBronze, boolean conquistasPrata, 
                                                 boolean conquistasOuro, String caminhoPNG) {
        try {
            BufferedImage imagem = new BufferedImage(LARGURA, ALTURA, BufferedImage.TYPE_INT_RGB);
            Graphics2D g2d = imagem.createGraphics();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            
            g2d.setColor(Color.WHITE);
            g2d.fillRect(0, 0, LARGURA, ALTURA);
            desenharHeader(g2d);
            
            desenharDadosDoador(g2d, nomeDoador, statusAptidao);
            
            int posicaoBadgeY = 240;
            int espacoEntreBadges = 220;
            int inicioX = 70;
            
            if (conquistasBronze) {
                desenharBadgeComImagem(g2d, inicioX, posicaoBadgeY, 
                    "/icons/conquista1.jpg", "BRONZE", "1 doação");
            }
            if (conquistasPrata) {
                desenharBadgeComImagem(g2d, inicioX + espacoEntreBadges, posicaoBadgeY, 
                    "/icons/conquista2.jpg", "PRATA", "3 doações");
            }
            if (conquistasOuro) {
                desenharBadgeComImagem(g2d, inicioX + (espacoEntreBadges * 2), posicaoBadgeY, 
                    "/icons/conquista3.jpg", "OURO", "5 doações");
            }
            
            desenharRodape(g2d);
            
            g2d.dispose();
            
            File outputFile = new File(caminhoPNG);
            outputFile.getParentFile().mkdirs();
            return ImageIO.write(imagem, "PNG", outputFile);
            
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    private static void desenharHeader(Graphics2D g2d) {
        g2d.setColor(COR_HEADER);
        g2d.fillRect(0, 0, LARGURA, 100);
        
        g2d.setColor(COR_TEXTO_CLARO);
        g2d.setFont(new Font("Arial", Font.BOLD, 42));
        g2d.drawString("HEMOMINAS", 30, 55);
        
        g2d.setFont(new Font("Arial", Font.PLAIN, 16));
        g2d.drawString("Cartão de Conquistas", 30, 80);
    }
    
    private static void desenharDadosDoador(Graphics2D g2d, String nomeDoador, String statusAptidao) {
        int y = 150;
        
        g2d.setColor(COR_TEXTO_ESCURO);
        g2d.setFont(new Font("Arial", Font.BOLD, 32));
        g2d.drawString(nomeDoador, 40, y);
        
        g2d.setColor(new Color(100, 100, 100));
        g2d.setFont(new Font("Arial", Font.PLAIN, 14));
        g2d.drawString(statusAptidao, 40, y + 30);
    }
    
    private static void desenharBadgeComImagem(Graphics2D g2d, int x, int y, 
                                               String caminhoImagem, String tipoNome, 
                                               String descricao) {
        try {
            InputStream is = PNGGenerator.class.getResourceAsStream(caminhoImagem);
            if (is == null) {
                System.err.println("Imagem não encontrada: " + caminhoImagem);
                return;
            }
            
            BufferedImage badge = ImageIO.read(is);
            is.close();
            
            Image scaledBadge = badge.getScaledInstance(TAMANHO_BADGE, TAMANHO_BADGE, 
                Image.SCALE_SMOOTH);
            
            g2d.drawImage(scaledBadge, x, y, null);
            
            g2d.setColor(COR_TEXTO_ESCURO);
            g2d.setFont(new Font("Arial", Font.BOLD, 12));
            FontMetrics fm = g2d.getFontMetrics();
            int labelX = x + (TAMANHO_BADGE - fm.stringWidth(tipoNome)) / 2;
            g2d.drawString(tipoNome, labelX, y + TAMANHO_BADGE + 25);
            
            g2d.setColor(new Color(120, 120, 120));
            g2d.setFont(new Font("Arial", Font.PLAIN, 11));
            fm = g2d.getFontMetrics();
            int descX = x + (TAMANHO_BADGE - fm.stringWidth(descricao)) / 2;
            g2d.drawString(descricao, descX, y + TAMANHO_BADGE + 40);
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private static void desenharRodape(Graphics2D g2d) {
        int yRodape = ALTURA - 50;
        
        g2d.setColor(new Color(240, 245, 250));
        g2d.fillRect(0, yRodape - 20, LARGURA, 70);
        
        g2d.setColor(COR_HEADER);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawLine(0, yRodape - 20, LARGURA, yRodape - 20);
        
        g2d.setColor(COR_HEADER);
        g2d.setFont(new Font("Arial", Font.BOLD, 13));
        String mensagem1 = "Doe sangue. Inspire outras vidas.";
        FontMetrics fm = g2d.getFontMetrics();
        int x1 = (LARGURA - fm.stringWidth(mensagem1)) / 2;
        g2d.drawString(mensagem1, x1, yRodape);
        
        g2d.setColor(new Color(100, 100, 100));
        g2d.setFont(new Font("Arial", Font.ITALIC, 11));
        String mensagem2 = "Compartilhe essa conquista!";
        fm = g2d.getFontMetrics();
        int x2 = (LARGURA - fm.stringWidth(mensagem2)) / 2;
        g2d.drawString(mensagem2, x2, yRodape + 20);
    }
    
    public static boolean gerarCartaoSimples(String nomeDoador, String descricaoConquista, 
                                              String caminhoSalvar) {
        return gerarCartaoConquistas(nomeDoador, descricaoConquista, true, true, true, caminhoSalvar);
    }
}
