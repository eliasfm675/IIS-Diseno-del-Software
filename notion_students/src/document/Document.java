package document;

import java.io.PrintWriter;
import java.util.*;

public class Document implements Block 
{
    private List<Block> blocks = new ArrayList<Block>();

    public void addBlock(Block block) 
    {
        blocks.add(block);
    }

    public int size() 
    {
        return blocks.size();
    }

    public Block getBlock(int index) 
    {
        return blocks.get(index);
    }

    @Override
    public void generateHTML(PrintWriter writer) 
    {
        writer.println("<!DOCTYPE html>");
        writer.println("<head>");
        writer.println("  <meta charset=\"UTF-8\">");
        writer.println("  <style type=\"text/css\">");
        writer.println("    body { font-family: Calibri; margin-left: 5em; }");
        writer.println("  </style>");
        writer.println("</head>");
        writer.println("<body>");

        for (Block block : blocks) {
            block.generateHTML(writer);
        }

        writer.println("</body>");
        writer.println("</html>");
    }

    @Override
    public void generateMarkdown(PrintWriter writer) 
    {
        for (Block block : blocks) {
            block.generateMarkdown(writer);
        }
    }
}
