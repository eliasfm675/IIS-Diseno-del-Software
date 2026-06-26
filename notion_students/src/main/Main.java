package main;

import document.*;
import java.io.*;

import blocks.*;

public class Main 
{
    public static void main(String[] args) throws Exception 
    {
        Document doc = new Document();

        createTestDocument(doc);

        PrintWriter htmlFile = new PrintWriter(new FileWriter("html_page.html"));
        doc.generateHTML(htmlFile);
        htmlFile.close();

        PrintWriter mdFile = new PrintWriter(new FileWriter("md_page.md"));
        doc.generateMarkdown(mdFile);
        mdFile.close();
    }

    private static void createTestDocument(Document doc) 
    {
        doc.addBlock(new Header("Historia de Roma"));
        doc.addBlock(new Image("./images/Coliseo.jpg"));
        doc.addBlock(new Header("Capitulo 1. La República"));
        doc.addBlock(new Text("Lorem ipsum Republicum..."));
        doc.addBlock(new Separator());
        doc.addBlock(new Header("Capitulo 2. El Imperio"));
        doc.addBlock(new Text("Lorem ipsum Imperium..."));
        doc.addBlock(new Separator());
        doc.addBlock(new Checkbox("Marcar como favorito", true));
        doc.addBlock(new Link("Ver más de la historia de Roma en Wikipedia", "https://es.wikipedia.org/wiki/Roma"));
    }
}
