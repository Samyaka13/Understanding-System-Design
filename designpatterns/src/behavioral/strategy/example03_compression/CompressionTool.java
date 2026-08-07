package behavioral.strategy.example03_compression;

public class CompressionTool {
    private final CompressionMethod tool;

    public CompressionTool(CompressionMethod tool) {
        this.tool = tool;
    }

    public void compressing(String fileName){
        tool.compress(fileName);
    }
}
