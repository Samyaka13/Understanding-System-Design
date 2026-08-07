package behavioral.strategy.example03_compression;

public class RarCompressor implements CompressionMethod{
    @Override
    public void compress(String fileName) {
        System.out.println("Compressing" + fileName + " using RAR");

    }
}
