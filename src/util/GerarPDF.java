/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.FileOutputStream;

public class GerarPDF {

    public static void criarPDF() {

        try {

            Document documento = new Document();

            PdfWriter.getInstance(
                    documento,
                    new FileOutputStream("Relatorio.pdf")
            );

            documento.open();

            documento.add(
                    new Paragraph(
                            "RELATORIO DO SISTEMA DE CLINICA MEDICA"
                    )
            );

            documento.add(
                    new Paragraph(
                            "PDF gerado com sucesso!"
                    )
            );

            documento.close();

            javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "PDF criado com sucesso!"
            );

        } catch (Exception e) {

            javax.swing.JOptionPane.showMessageDialog(
                    null,
                    e.getMessage()
            );

        }

    }

}