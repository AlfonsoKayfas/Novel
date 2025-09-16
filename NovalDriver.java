public class NovalDriver {
  
    public static void main(String[] args) {
        // Membuat objek Novel
        Novel novel1 = new Novel("978-623-1234-56-7", "Andrea Hirata", "Laskar Pelangi", "Drama", 75000);
        Novel novel2 = new Novel("978-623-9876-54-3", "Tere Liye", "Hafalan Shalat Delisa", "Religi", 65000);

        // Menampilkan informasi novel
        novel1.displayInfo();
        novel2.displayInfo();

        // Mengubah harga novel dengan setter
        novel2.setPrice(70000);

        // Menampilkan kembali setelah diubah
        System.out.println("Setelah update harga:");
        novel2.displayInfo();
    }
}


