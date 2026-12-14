package chap07;

public class ProductMain {

    public static void main(String[] args) {
        Product notebook = new Product("ノート", 150);

        notebook.showInfo();

        notebook.setPrice(180);
        notebook.showInfo();

        notebook.setPrice(-100); // 正しくない値は退けられる
        notebook.showInfo();
    }
}