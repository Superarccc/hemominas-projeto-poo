package br.vianna.hemominas.service;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.imageio.ImageIO;

public class CartaoConquistaGenerator {
    private static final int LARGURA = 400;
    private static final int ALTURA = 300;
    private static final Color CORVERMELHA_HEMOMINAS = new Color(220, 20, 60);
    private static final Color COR_FUNDO_CLARO = new Color(245, 245, 245);
    private static final Color COR_FUNDO_ESCURO = new Color(60, 60, 60);
    private static final Color COR_TEXTO_PRINCIPAL = new Color(33, 33, 33);
    private static final Color COR_TEXTO_SECUNDARIO = new Color(120, 120, 120);
    private static final Color COR_DESTAQUE = new Color(255, 215, 0);
    private static final Font FONTE_TITULO = new Font("Arial", Font.BOLD, 28);
    private static final Font FONTE_DESCRICAO = new Font("Arial", Font.PLAIN, 16);
    private static final Font FONTE_DATA = new Font("Arial", Font.ITALIC, 12);
    
    public boolean gerarCartaoConquista(String nomeConquista, String descricao, String caminhoPNG) {
        try {
            BufferedImage imagem = new BufferedImage(LARGURA, ALTURA, BufferedImage.TYPE_INT_RGB);
            Graphics2D g2d = imagem.createGraphics();
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            
            desenharBackground(g2d);
            desenharBorda(g2d);
            desenharConteudo(g2d, nomeConquista, descricao);
            g2d.dispose();
            File arquivo = new File(caminhoPNG);
            return ImageIO.write(imagem, "png", arquivo);
            
        } catch (IOException e) {
            System.err.println("Erro ao gerar cartão de conquista: " + e.getMessage());
            return false;
        }
    }
    
    private void desenharBackground(Graphics2D g2d) {
        g2d.setColor(COR_FUNDO_CLARO);
        g2d.fillRect(0, 0, LARGURA, ALTURA);
        g2d.setColor(CORVERMELHA_HEMOMINAS);
        g2d.fillRect(0, 0, LARGURA, 80);
        for (int i = 0; i < 80; i++) {
            float alpha = 1.0f - (i / 80.0f) * 0.3f;
            int r = (int) (220 * alpha);
            int verde = (int) (20 * alpha);
            int b = (int) (60 * alpha);
            g2d.setColor(new Color(r, verde, b));
            g2d.drawLine(0, i, LARGURA, i);
        }
    }
    
    private void desenharBorda(Graphics2D g2d) {
        g2d.setColor(CORVERMELHA_HEMOMINAS);
        g2d.setStroke(new BasicStroke(3.0f));
        
        RoundRectangle2D borda = new RoundRectangle2D.Float(2, 2, LARGURA - 4, ALTURA - 4, 20, 20);
        g2d.drawRoundRect(2, 2, LARGURA - 4, ALTURA - 4, 20, 20);
    }
    
    private void desenharConteudo(Graphics2D g2d, String nomeConquista, String descricao) {
        int margemX = 30;
        int margemY = 110;
        int larguraUtil = LARGURA - (2 * margemX);
        
        g2d.setColor(Color.WHITE);
        g2d.setFont(FONTE_TITULO);
        
        String titulo = nomeConquista != null ? nomeConquista : "Conquista";
        int larguraTitulo = g2d.getFontMetrics().stringWidth(titulo);
        int xTitulo = (LARGURA - larguraTitulo) / 2;
        g2d.drawString(titulo, xTitulo, 55);
        
        g2d.setColor(COR_TEXTO_PRINCIPAL);
        g2d.setFont(FONTE_DESCRICAO);
        
        String descricaoTexto = descricao != null ? descricao : "Parabéns por sua contribuição!";
        
        String[] linhas = quebraTexto(descricaoTexto, larguraUtil, g2d);
        int yAtual = margemY;
        for (String linha : linhas) {
            g2d.drawString(linha, margemX, yAtual);
            yAtual += 30;
        }
        
        g2d.setColor(COR_TEXTO_SECUNDARIO);
        g2d.setFont(FONTE_DATA);
        String data = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        String textoData = "Gerado em: " + data;
        int larguraData = g2d.getFontMetrics().stringWidth(textoData);
        g2d.drawString(textoData, LARGURA - margemX - larguraData, ALTURA - 20);
        
        g2d.setColor(COR_DESTAQUE);
        g2d.fillOval(LARGURA - 50, 20, 30, 30);
    }
    
    private String[] quebraTexto(String texto, int larguraMax, Graphics2D g2d) {
        java.util.List<String> linhas = new java.util.ArrayList<>();
        String[] palavras = texto.split(" ");
        
        StringBuilder linhaAtual = new StringBuilder();
        for (String palavra : palavras) {
            String testeLinha = linhaAtual.length() > 0 
                ? linhaAtual + " " + palavra 
                : palavra;
            
            int larguraTesteLinha = g2d.getFontMetrics().stringWidth(testeLinha);
            
            if (larguraTesteLinha <= larguraMax) {
                linhaAtual = new StringBuilder(testeLinha);
            } else {
                if (linhaAtual.length() > 0) {
                    linhas.add(linhaAtual.toString());
                }
                linhaAtual = new StringBuilder(palavra);
            }
        }
        
        if (linhaAtual.length() > 0) {
            linhas.add(linhaAtual.toString());
        }
        
        return linhas.toArray(new String[0]);
    }
    
    public boolean gerarCartaoOuro(String nomeConquista, String descricao, String caminhoPNG) {
        try {
            BufferedImage imagem = new BufferedImage(LARGURA, ALTURA, BufferedImage.TYPE_INT_RGB);
            Graphics2D g2d = imagem.createGraphics();
            
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            
            g2d.setColor(COR_DESTAQUE);
            g2d.fillRect(0, 0, LARGURA, ALTURA);
            
            g2d.setColor(CORVERMELHA_HEMOMINAS);
            g2d.fillRect(0, 0, LARGURA, 80);
            
            g2d.setColor(Color.BLACK);
            g2d.setStroke(new BasicStroke(2.0f));
            g2d.drawRect(2, 2, LARGURA - 4, ALTURA - 4);
            
            g2d.setColor(Color.WHITE);
            g2d.setFont(FONTE_TITULO);
            String titulo = nomeConquista != null ? nomeConquista : "Conquista";
            int larguraTitulo = g2d.getFontMetrics().stringWidth(titulo);
            int xTitulo = (LARGURA - larguraTitulo) / 2;
            g2d.drawString(titulo, xTitulo, 55);
            
            g2d.setColor(COR_TEXTO_PRINCIPAL);
            g2d.setFont(FONTE_DESCRICAO);
            String descricaoTexto = descricao != null ? descricao : "Parabéns!";
            int larguraUtil = LARGURA - 60;
            String[] linhas = quebraTexto(descricaoTexto, larguraUtil, g2d);
            int yAtual = 130;
            for (String linha : linhas) {
                g2d.drawString(linha, 30, yAtual);
                yAtual += 30;
            }
            
            g2d.dispose();
            File arquivo = new File(caminhoPNG);
            return ImageIO.write(imagem, "png", arquivo);
            
        } catch (IOException e) {
            System.err.println("Erro ao gerar cartão ouro: " + e.getMessage());
            return false;
        }
    }
}
