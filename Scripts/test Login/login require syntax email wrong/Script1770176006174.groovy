import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling

try {

    WebUI.openBrowser('')
    WebUI.navigateToUrl('https://owner.supercoconut.net/login')

    WebUI.click(findTestObject('Page_Supercoconut Owner/Page_Supercoconut Owner/button_'))

    WebUI.verifyElementVisible(
        findTestObject('Page_Supercoconut Owner/Page_Supercoconut Owner/p__r1_-helper-text'),
        FailureHandling.STOP_ON_FAILURE
    )

    WebUI.verifyElementText(
        findTestObject('Page_Supercoconut Owner/Page_Supercoconut Owner/p__r1_-helper-text'),
        'กรุณาใส่อีเมล',
        FailureHandling.STOP_ON_FAILURE
    )

}
catch (Exception e) {

    WebUI.startScreenRecording()

    WebUI.takeScreenshot()

    WebUI.stopScreenRecording()

	WebUI.closeBrowser()
	
    throw new Exception('ไม่พบข้อความแจ้งเตือน กรุณาใส่อีเมล')
}

finally {

    WebUI.closeBrowser()
}