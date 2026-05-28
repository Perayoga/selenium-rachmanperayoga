package com.juaracoding.rachmanperayoga;

import com.juaracoding.rachmanperayoga.pages.CheckoutPage;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {
    private CheckoutPage checkoutPage;

    @BeforeClass
    public void setUp() {
        // PERBAIKAN SAFETY: Jaga-jaga jika fokus browser teralihkan, paksa ke halaman
        // cart
        if (!driver.getCurrentUrl().contains("cart.html")) {
            driver.get("https://www.saucedemo.com/cart.html");
        }
        checkoutPage = new CheckoutPage(driver);
    }

    @Test(priority = 1)
    public void testCheckoutNegatifFormKosong() {
        // Klik Checkout di halaman cart -> pindah ke halaman form (step one)
        checkoutPage.clickCheckout();

        // Submit form kosong -> memicu error
        checkoutPage.fillInformationForm("", "", "");

        String actualError = checkoutPage.getCheckoutFormErrorMessage();
        Assert.assertTrue(actualError.contains("Error: First Name is required"));

        // REFRESH DIPERLUKAN: Untuk membersihkan state error dan mengembalikan form ke
        // kondisi suci/kosong
        driver.navigate().refresh();
    }

    @Test(priority = 2)
    public void testCheckoutPositifSampaiSelesai() {
        // Karena di akhir test 1 kita melakukan refresh, robot perlu klik tombol
        // checkout sekali lagi
        // agar masuk kembali ke halaman form step-one yang bersih.
        if (driver.getCurrentUrl().contains("cart.html")) {
            checkoutPage.clickCheckout();
        }

        // ====================================================================
        // TEMPAT JEDA MANUAL (10 DETIK)
        // Saat ini browser berada di halaman form kosong, silakan ketik manual!
        // ====================================================================
        System.out.println("LOG INFO: Jeda dimulai! Silakan isi manual First Name, Last Name, & Zip Code...");
        try {
            Thread.sleep(10000); // Waktu berekspresi manual selama 10 detik
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("LOG INFO: Jeda selesai! Otomatisasi dilanjutkan oleh sistem.");
        // ====================================================================

        // Robot mengisi otomatis (jika tadi kamu belum selesai mengetik, ini akan
        // menimpa/melengkapi)
        checkoutPage.fillInformationForm("Rachman", "Perayoga", "16960");

        // Klik tombol Finish (Hanya bisa diklik setelah fillInformationForm sukses
        // pindah ke step-two)
        checkoutPage.clickFinish();

        // Validasi sukses akhir
        Assert.assertEquals(checkoutPage.getConfirmationMessage(), "Thank you for your order!");
    }
}