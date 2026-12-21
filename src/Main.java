public class Main {
    public static void main(String[] args) {
        System.out.println("BPR215 Ödev 1 | Furkan Say | 250053412");
        System.out.println("--------------------------------------------------");

        BrowserHistory history = new BrowserHistory("https://google.com");
        history.printState();

        history.visit("https://youtube.com");
        history.printState();

        history.visit("https://github.com");
        history.printState();

        history.visit("https://stackoverflow.com");
        history.printState();

        history.visit("https://wikipedia.org");
        history.printState();

        history.back();
        history.printState();

        history.back();
        history.printState();

        history.forward();
        history.printState();

        history.visit("https://linkedin.com");
        history.printState();

        while (history.back()) {
            history.printState();
        }
        history.printState();

        try {
            history.visit("http://guvensiz-site.com");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        history.printState();

        System.out.println("--------------------------------------------------");

        DownloadManager manager = new DownloadManager();
        manager.printState();

        manager.add(new Download("arsiv.zip", 50));
        manager.printState();

        manager.add(new Download("belge.pdf", 12));
        manager.printState();

        manager.add(new Download("cizim.png", 8));
        manager.printState();

        manager.add(new Download("ders.mp4", 120));
        manager.printState();

        manager.add(new Download("ekran.jpg", 5));
        manager.printState();

        manager.add(new Download("fatura.docx", 3));
        manager.printState();

        manager.processNext();
        manager.printState();

        manager.processNext();
        manager.printState();

        manager.processNext();
        manager.printState();

        manager.add(new Download("gorsel.svg", 4));
        manager.printState();

        manager.add(new Download("harita.pdf", 18));
        manager.printState();

        manager.add(new Download("islem.xlsx", 9));
        manager.printState();

        for (int i = 0; i < 6; i++) {
            manager.processNext();
            manager.printState();
        }

        manager.processNext();
        manager.printState();
    }
}
