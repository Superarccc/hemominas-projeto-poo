package br.vianna.hemominas.service;

import br.vianna.hemominas.dao.impl.ConquistaDesbloqueadaDAO;
import br.vianna.hemominas.dao.impl.DoacaoDAO;
import br.vianna.hemominas.model.Conquista;
import br.vianna.hemominas.model.ConquistaDesbloqueada;
import br.vianna.hemominas.model.user.Doador;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.sql.SQLException;
import java.util.List;
import javax.imageio.ImageIO;

public class CartaoConquistasService {
    private ConquistaDesbloqueadaDAO conquistaDesbloqueadaDAO;
    private DoacaoDAO doacaoDAO;

    public CartaoConquistasService() {
        this.conquistaDesbloqueadaDAO = new ConquistaDesbloqueadaDAO();
        this.doacaoDAO = new DoacaoDAO();
    }

    public BufferedImage renderizarCartao(Doador doador) throws SQLException {
        final int LARGURA = 800;
        final int ALTURA = 500;

        BufferedImage imagem = new BufferedImage(LARGURA, ALTURA, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = imagem.createGraphics();

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        g2d.setColor(new Color(245, 246, 250));
        g2d.fillRect(0, 0, LARGURA, ALTURA);

        g2d.setColor(new Color(198, 40, 40));
        g2d.setStroke(new BasicStroke(4));
        g2d.drawRect(0, 0, LARGURA - 1, ALTURA - 1);

        g2d.setColor(new Color(198, 40, 40));
        g2d.fillRect(0, 0, LARGURA, 80);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("SansSerif", Font.BOLD, 24));
        g2d.drawString("HEMOMINAS", 30, 50);

        g2d.setFont(new Font("SansSerif", Font.PLAIN, 16));
        g2d.drawString("Cartão de Conquistas", 30, 70);

        g2d.setColor(new Color(0, 51, 102));
        g2d.setFont(new Font("SansSerif", Font.BOLD, 32));
        g2d.drawString(doador.getNome(), 30, 140);

        int totalDoacoes = contarDoacoesConcluidas(doador.getId());
        g2d.setColor(new Color(100, 100, 100));
        g2d.setFont(new Font("SansSerif", Font.PLAIN, 18));
        g2d.drawString("Doador de sangue • " + totalDoacoes + " doações concluídas", 30, 170);

        int y_medalhas = 220;
        int espacoMedalhas = 240;

        List<ConquistaDesbloqueada> conquistas = conquistaDesbloqueadaDAO.listarPorDoador(doador.getId());

        desenharMedalha(g2d, 50, y_medalhas, "BRONZE", "1 doação", new Color(205, 127, 50), conquistas, 1);

        desenharMedalha(g2d, espacoMedalhas + 50, y_medalhas, "PRATA", "3 doações", new Color(192, 192, 192), conquistas, 3);

        desenharMedalha(g2d, espacoMedalhas * 2 + 50, y_medalhas, "OURO", "5 doações", new Color(255, 215, 0), conquistas, 5);

        g2d.setColor(new Color(230, 240, 250));
        g2d.fillRect(0, 420, LARGURA, 80);

        g2d.setColor(new Color(198, 40, 40));
        g2d.setFont(new Font("SansSerif", Font.BOLD, 16));
        g2d.drawString("Doe sangue. Inspire outras vidas.", 150, 450);

        g2d.setColor(new Color(100, 100, 100));
        g2d.setFont(new Font("SansSerif", Font.PLAIN, 14));
        g2d.drawString("Compartilhe essa conquista!", 180, 475);

        g2d.dispose();
        return imagem;
    }

    private void desenharMedalha(Graphics2D g2d, int x, int y, String nome, String requisito, Color cor, List<ConquistaDesbloqueada> conquistas, int indiceConquista) {
        boolean desbloqueada = conquistas.stream()
            .anyMatch(c -> c.getConquista().getRequisitoDoacoes() == indiceConquista);

        g2d.setColor(desbloqueada ? cor : new Color(200, 200, 200));
        g2d.fillOval(x, y, 80, 80);

        g2d.setColor(new Color(100, 100, 100));
        g2d.setStroke(new BasicStroke(2));
        g2d.drawOval(x, y, 80, 80);

        g2d.setColor(desbloqueada ? new Color(0, 51, 102) : new Color(150, 150, 150));
        g2d.setFont(new Font("SansSerif", Font.BOLD, 12));
        g2d.drawString(nome, x - 10, y + 110);

        g2d.setFont(new Font("SansSerif", Font.PLAIN, 11));
        g2d.drawString(requisito, x - 20, y + 125);
    }

    public boolean salvarComoPNG(BufferedImage imagem, String caminhoArquivo) throws Exception {
        File arquivo = new File(caminhoArquivo);
        return ImageIO.write(imagem, "png", arquivo);
    }

    private int contarDoacoesConcluidas(int doadorId) {
        try {
            return doacaoDAO.listarPorDoador(doadorId).stream()
                .filter(d -> "CONCLUIDA".equals(d.getStatus().toString()))
                .toList()
                .size();
        } catch (SQLException e) {
            System.err.println("Erro ao contar doações: " + e.getMessage());
            return 0;
        }
    }
}
