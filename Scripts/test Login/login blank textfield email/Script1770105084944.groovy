import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.model.FailureHandling as FailureHandling


WebUI.openBrowser('https://owner.supercoconut.net/login')

WebUI.click(findTestObject('Page_Supercoconut Owner/Page_Supercoconut Owner/button_'))

WebUI.verifyElementVisible(findTestObject('Page_Supercoconut Owner/Page_Supercoconut Owner/p__r1_-helper-text'))

WebUI.verifyElementText(
    findTestObject('Page_Supercoconut Owner/Page_Supercoconut Owner/p__r1_-helper-text'),
    'กรุณาใส่อีเมล',
    FailureHandling.STOP_ON_FAILURE
)

WebUI.takeFullPageScreenshot()

WebUI.closeBrowser()
