@Registration
Feature: Amazon India Registration Flow

  Scenario: Register as a new user starting from Sign-In
    Given user opens the Amazon Sign-In page "https://www.amazon.in/ap/signin?openid.pape.max_auth_age=0&openid.return_to=https%3A%2F%2Fwww.amazon.in%2F%3Ftag%3Dmsndeskabkin-21%26ref%3Dnav_ya_signin%26adgrpid%3D1317216540160148%26hvadid%3D82326299627209%26hvnetw%3Do%26hvqmt%3De%26hvbmt%3Dbe%26hvdev%3Dc%26hvlocint%3D%26hvlocphy%3D224283%26hvtargid%3Dkwd-82326918609608%3Aloc-90%26hydadcr%3D5623_2377284%26mcid%3Df13fcffd1964377ea436bb8da9e6f147%26msclkid%3D7619b696feff1e11e054df27ba3ba0db&openid.identity=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.assoc_handle=inflex&openid.mode=checkid_setup&openid.claimed_id=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0%2Fidentifier_select&openid.ns=http%3A%2F%2Fspecs.openid.net%2Fauth%2F2.0"
    When user enters the email "en22cs301947@medicaps.ac.in" and clicks continue
    And user clicks on Proceed to create an account
    And user enters name "Shubhi Sharma", mobile "6266545208", and password "shubhi 123"
    Then the registration process should be initiated