package behavioral.strategy.example03_compression;

public class Main {
    static void main(String[] args) {
        CompressionMethod method1 = new RarCompressor();
        CompressionTool tool = new CompressionTool(method1);
        tool.compressing("New_file");
    }
}
