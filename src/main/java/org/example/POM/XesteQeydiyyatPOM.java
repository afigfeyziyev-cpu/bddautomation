package org.example.POM;

import org.openqa.selenium.By;

public class XesteQeydiyyatPOM {

    public static final By username = By.id("UserName-inputEl");
    public static final By loginButtonImg = By.id("netimagebutton-1013");
    public static final By password = By.name("Password");
    public static final By chevronClosed = By.cssSelector("span.chevron.closed");
    public static final By hospitalLink = By.cssSelector("a[href='/ResmiKayit/Dashboard']");
    public static final By icbariLogo = By.id("panel-1010-body");
    public static final By userProfile = By.cssSelector("div.user .name");
    public static final By loadingIcon = By.cssSelector("div[class='loading-indicator']");
    public static final By finNo = By.id("HizliHastaArama_Kelime-inputEl");
    public static final By finNoerrormsg=By.id("messagebox-1001-displayfield-inputEl");
    public static final By dropdownIcon = By.xpath("//div[contains(@class, 'x-form-arrow-trigger') and @role='button' and @special='1']");
    public static final By ecnebi=By.xpath("//li[text()='Əcnəbi']");
    public static final By bmtqacqin=By.xpath("//li[text()='BMT Qaçqın' and contains(@class, 'x-boundlist-item')]");
    public static final By mom=By.xpath("//div[@role='button' and contains(@class, 'x-form-arrow-trigger') and @special='1']");
    public static final By xesteaxtarbutton= By.xpath("//span[@class='x-btn-inner x-btn-inner-center' and text()='Xəstə axtar']");
    public static final By xesteaxtarerrormsg=By.xpath("//div[@id='messagebox-1001-displayfield-inputEl' and contains(text(),'Zəhmət olmasa')]");
    public static final By soyadboserrormsg = By.cssSelector("div#messagebox-1001-displayfield-inputEl");
    public static final By name=By.id("HastaAraSearch_Adi-inputEl");
    public static final By surname=By.id("HastaAraSearch_SoyAdi-inputEl");
    public static final By xestemelumati=By.xpath("//div[@unselectable='on' and contains(@class, 'x-grid-cell-inner') and text()='6L806UQ']");
    public static final By muracietsebeti=By.xpath("//*[text()='Yadda saxlama əməliyyatı uğurla tamamlandı']");
    public static final By yenimuayinef3=By.xpath("//span[text()='[F3] Yeni Müayinə']");
    public static final By errormsgf3=By.xpath("//div[contains(text(), 'Zəhmət olmasa xəstənin məlumatlarını tam daxil edin')]");
    public static final By hekimsiyahisi1=By.id("YeniMuayenePoliklinikSecimiForm_UzmanlikKodu-inputEl");
    public static final By hekimkardioloq=By.xpath("//li[text()='Həkim - Kardioloq']");
    public static final By sobesiyahisi=By.id("YeniMuayenePoliklinikSecimiForm_PoliklinikId-inputEl");
    public static final By sobeSecimi = By.xpath("//li[contains(text(),'Əfəndiyeva Aybəniz')]");
    public static final By yenumuayinef2=By.id("btnYeniMuayeneEkrani-btnInnerEl");
    public static final By baglaButton1 = By.xpath("//*[.='Bağla']");
    public static final By umumicerrah=By.xpath("//div[text()='Ümumi Cərrah - Əzizova Yeganə Fazil']");
    public static final By cardiologyRow = By.xpath("//div[@class='x-grid-cell-inner ' and normalize-space(text())='Kardiologiya Poliklinika - Kərimova Nərminə Şövkət']");
    public static final By cardiologyRow2=By.xpath("//input[@id='YeniMuayenePoliklinikSecimiForm_PoliklinikId-inputEl']");
    public static final By xidmetgirisi = By.xpath("//span[text()='Xidmət girişi']");
    public static final By xidmetadi = By.xpath("//input[@name='Kelime' and contains(@placeholder, 'Xidmətin adı')]");
    public static final By xidmetEKQ=By.xpath("//span[starts-with(@id, 'button-') and contains(@class, 'icon-add')]");
    public static final By xidmetelavebutton = By.xpath("//span[text()='[F2] Xəstəyə Əlavə Et']");
}
