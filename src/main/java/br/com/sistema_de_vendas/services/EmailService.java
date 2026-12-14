package br.com.sistema_de_vendas.services;

import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {

    private final JavaMailSender mailSender;
    private final String remetentePadrao;

    public EmailService(
            JavaMailSender mailSender,
            @Value("${app.mail.from}") String remetentePadrao) {
        this.mailSender = mailSender;
        this.remetentePadrao = remetentePadrao != null ? remetentePadrao.trim() : "";
    }

    public void enviarHtml(String para, String assunto, String htmlBody) {
        enviar(para, assunto, htmlBody, null, null, null);
    }

    public void enviarComAnexo(
            String para,
            String assunto,
            String htmlBody,
            String nomeArquivo,
            byte[] conteudoAnexo,
            String contentType) {
        enviar(para, assunto, htmlBody, nomeArquivo, conteudoAnexo, contentType);
    }

    private void enviar(
            String para,
            String assunto,
            String htmlBody,
            String nomeArquivo,
            byte[] conteudoAnexo,
            String contentType) {
        if (remetentePadrao.isBlank()) {
            throw new IllegalStateException("Remetente de e-mail (app.mail.from) não configurado");
        }
        if (para == null || para.isBlank()) {
            throw new IllegalArgumentException("Destinatário de e-mail não informado");
        }

        try {
            MimeMessage message = mailSender.createMimeMessage();
            boolean temAnexo = conteudoAnexo != null && conteudoAnexo.length > 0;
            MimeMessageHelper helper = new MimeMessageHelper(
                    message,
                    temAnexo,
                    StandardCharsets.UTF_8.name());

            helper.setFrom(remetentePadrao);
            helper.setTo(para.trim());
            helper.setSubject(assunto);
            helper.setText(htmlBody, true);

            if (temAnexo) {
                String arquivoFinal = (nomeArquivo != null && !nomeArquivo.isBlank())
                        ? nomeArquivo.trim()
                        : "anexo.bin";
                String mimeFinal = (contentType != null && !contentType.isBlank())
                        ? contentType.trim()
                        : "application/octet-stream";

                helper.addAttachment(arquivoFinal, new ByteArrayResource(conteudoAnexo), mimeFinal);
            }

            mailSender.send(message);
        } catch (MessagingException e) {
            throw new IllegalStateException("Falha ao montar ou enviar e-mail para " + para.trim(), e);
        }
    }
}