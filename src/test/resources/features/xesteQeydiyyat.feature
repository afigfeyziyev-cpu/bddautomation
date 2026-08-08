Feature: Patient Registration System Login

  @its1
  Scenario: Successful login to the patient registration system
    Given the user go to the "https://preprod.its.gov.az/"
    When the user opens the patient registration system
    And the user enters username "Zabbasov" and password "147369Ad*"
    And the user clicks the login button
    Then the user verify the success login

  @its2
  Scenario: Open the patient registration form
    Given the user go to the "https://preprod.its.gov.az/"
    When the user opens the patient registration system
    And the user enters username "Zabbasov" and password "147369Ad*"
    And the user clicks the login button
    And the user opens the menu
    And  the user clicks the hospital link
    Then the user open the patient registration form

  @fin
  Scenario: Patient search with invalid FIN NO
    Given the user go to the "https://preprod.its.gov.az/"
    When the user opens the patient registration system
    And the user enters username "Zabbasov" and password "147369Ad*"
    And the user clicks the login button
    And the user opens the menu
    And the user clicks the hospital link
    And the user open the patient registration form
    And the user enters invalid FIN NO as "123"
    And the user presses the Enter key
    Then the user should see the warning message "Fin No 7 simvol olmalıdır!"

  @citizen1
  Scenario: When "Ecnebi" is selected in the "Citizen type" selection section, FIN NO search returns no result
    Given the user go to the "https://preprod.its.gov.az/"
    When the user opens the patient registration system
    And the user enters username "Zabbasov" and password "147369Ad*"
    And the user clicks the login button
    And the user opens the menu
    And the user clicks the hospital link
    And the user open the patient registration form
    And the user clicks the dropdown toggle to open the "Citizen type" selection list
    And the user selects "Ecnebi" from the "Citizen type" selection section
    And the user enters "6L806UQ" into the FIN NO field
    And the user presses the Enter key
    Then the user should see the warning message "Fin No ilə məlumat tapılmadı."

  @citizen2
  Scenario: When "BMT Qacqin" is selected in the "Citizen type" selection section, FIN NO search returns no result
    Given the user go to the "https://preprod.its.gov.az/"
    When the user opens the patient registration system
    And the user enters username "Zabbasov" and password "147369Ad*"
    And the user clicks the login button
    And the user opens the menu
    And the user clicks the hospital link
    And the user open the patient registration form
    And the user clicks the dropdown toggle to open the "Citizen type" selection list
    And the user chooses "BMT Qacqin" from the "Citizen type" dropdown menu
    And the user enters "6L806UQ" into the FIN NO field
    And the user presses the Enter key
    Then the user should see the warning message "Fin No ilə məlumat tapılmadı."

  @citizen3(?)
  Scenario: When "MOM" is selected in the "Citizen type" selection section, FIN NO search returns no result
    Given the user go to the "https://preprod.its.gov.az/"
    When the user opens the patient registration system
    And the user enters username "Zabbasov" and password "147369Ad*"
    And the user clicks the login button
    And the user opens the menu
    And the user clicks the hospital link
    And the user open the patient registration form
    And the user clicks the dropdown toggle to open the "Citizen type" selection list
    And the user selects 'MOM' from the 'Citizen type' dropdown list
    And the user enters "6L806UQ" into the FIN NO field
    And the user presses the Enter key
    Then the user should see the warning message "Fin No ilə məlumat tapılmadı."


  @test
  Scenario: A warning should appear if the patient name and surname field are empty
    Given the user go to the "https://preprod.its.gov.az/"
    When the user opens the patient registration system
    And the user enters username "Zabbasov" and password "147369Ad*"
    And the user clicks the login button
    And the user opens the menu
    And the user clicks the hospital link
    And the user open the patient registration form
    And the user clicks the "Xeste axtar" button
    And the user opens patient registration form
    And the user leaves the entire field blank
    Then the user should be shown a warning message "Zəhmət olmasa, axtarış parametrlərini daxil edin"

  @test2
  Scenario: Type the patient's first name, a warning should appear if the last name field is empty
    Given the user go to the "https://preprod.its.gov.az/"
    When the user opens the patient registration system
    And the user enters username "Zabbasov" and password "147369Ad*"
    And the user clicks the login button
    And the user opens the menu
    And the user clicks the hospital link
    And the user open the patient registration form
    And the user clicks the "Xeste axtar" button
    And the user opens patient registration form
    And the user enters "Afiq" into the name field
    And the user leaves the entire field blank
    Then Then the user should see the warning message "Zəhmət olmasa, adi daxil edin" on the screen.

  @test3
  Scenario:Type the patient's last name, a warning should appear if the name field is empty
    Given the user go to the "https://preprod.its.gov.az/"
    When the user opens the patient registration system
    And the user enters username "Zabbasov" and password "147369Ad*"
    And the user clicks the login button
    And the user opens the menu
    And the user clicks the hospital link
    And the user open the patient registration form
    And the user clicks the "Xeste axtar" button
    And the user opens patient registration form
    And the user types "Feyziyev" in the last name field
    And the user leaves the entire field blank
    Then Then the user should see the warning message "Zəhmət olmasa, adi daxil edin" on the screen.

  @test4
  Scenario: Search for information by entering the patient's first and last name
    Given the user go to the "https://preprod.its.gov.az/"
    When the user opens the patient registration system
    And the user enters username "Zabbasov" and password "147369Ad*"
    And the user clicks the login button
    And the user opens the menu
    And the user clicks the hospital link
#    And the user open the patient registration form
    And the user clicks the "Xeste axtar" button
    And the user opens patient registration form
    And the user enters "Afiq" into the name field
    And the user types "Feyziyev" in the last name field
    And the user leaves the entire field blank
    And the user double-clicks on the patient information that opens
    And the user closes the pop-up window
    Then the user confirms that the patient's information has been completely copied

  @test5
  Scenario: Patient search with finNo
    Given the user go to the "https://preprod.its.gov.az/"
    When the user opens the patient registration system
    And the user enters username "Zabbasov" and password "147369Ad*"
    And the user clicks the login button
    And the user opens the menu
    And the user clicks the hospital link
#    And the user open the patient registration form
    And the user enters invalid FIN NO as "6L808UQ"
    And the user presses the Enter key
    Then the user confirms that the patient's information has been completely copied

  @test6
  Scenario: Showing an error message when attempting to add a new examination without entering required patient information
    Given the user go to the "https://preprod.its.gov.az/"
    When the user opens the patient registration system
    And the user enters username "Zabbasov" and password "147369Ad*"
    And the user clicks the login button
    And the user opens the menu
    And the user clicks the hospital link
#    And the user open the patient registration form
    And the user leaves the patient information fields empty
    And the user clicks the "[F3] Yeni Müayinə" button or presses the fn+F3 shortcut key
    Then the user sees the error message "Zəhmət olmasa xəstənin məlumatlarını tam daxil edin...*Adı*Soyadı*Cins*Təskilati" on the screen

  @test7
  Scenario: Yeni müayine penceresinde şöbe seçilmedikde xeta mesajının gösterilmesi
    Given the user go to the "https://preprod.its.gov.az/"
    When the user opens the patient registration system
    And the user enters username "Zabbasov" and password "147369Ad*"
    And the user clicks the login button
    And the user opens the menu
    And the user clicks the hospital link
#    And the user open the patient registration form
    And the user enters invalid FIN NO as "6L806UQ"
    And the user presses the Enter key
#    And the user closes the pop-up window
    And the user presses the "[F3] Yeni Müayinə" button
    And the user opens the doctor list
    And the user chooses any doctor
    And the user presses the "[F2]Yeni Muayine" button or fn+F2
    Then the user confirms that there are no changes on the screen.

  @test8
  Scenario: Xesteye ugurla yeni muayine elave olunmasi
    Given the user go to the "https://preprod.its.gov.az/"
    When the user opens the patient registration system
    And the user enters username "Zabbasov" and password "147369Ad*"
    And the user clicks the login button
    And the user opens the menu
    And the user clicks the hospital link
#    And the user open the patient registration form
    And the user enters invalid FIN NO as "65ATJBG"
    And the user presses the Enter key
#    And the user closes the pop-up window
    And the user presses the "[F3] Yeni Müayinə" button
    And the user opens the stove list
    And the user selects any stove
    And the user presses the "[F2]Yeni Muayine" button or fn+F2
    Then the user confirms that the inspection has been added

  @test9
  Scenario: Xesteye elave olunmus muayineye esasen xidmetler elave edilmesi
    Given the user go to the "https://preprod.its.gov.az/"
    When the user opens the patient registration system
    And the user enters username "Zabbasov" and password "147369Ad*"
    And the user clicks the login button
    And the user opens the menu
    And the user clicks the hospital link
#    And the user open the patient registration form
    And the user enters invalid FIN NO as "6L806UQ"
    And the user presses the Enter key
#    And the user closes the pop-up window
    And the user presses the "[F3] Yeni Müayinə" button
    And the user opens the doctor list
    And the user chooses any doctor
    And the user finds the cardiology department
    And the user selects the appropriate oven
    And the user presses the "[F2]Yeni Muayine" button or fn+F2
    And the user clicks on the "Xidmet girisi" button
    And the user searches for the appropriate service in the pop-up window
    And the user adds one of the options
    And the user finally clicks "F2 Xesteye elave et"
    Then the user tests whether the service was successfully added






















