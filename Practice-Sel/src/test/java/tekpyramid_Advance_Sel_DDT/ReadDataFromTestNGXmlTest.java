package tekpyramid_Advance_Sel_DDT;

import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class ReadDataFromTestNGXmlTest {
	
	@Test
	public void sampleTest(XmlTest test) {
		
		System.out.println("execute sampleTest");
		System.out.println(test.getParameter("browser"));
		System.out.println(test.getParameter("url"));
		System.out.println(test.getParameter("username"));
		System.out.println(test.getParameter("password"));
	
//	@Test
//	public void m1(XmlTest test)
//	{
//		System.out.println("Execute Test");
//		System.out.println(test.getParameter("browser"));
//		System.out.println(test.getParameter("url"));
//		System.out.println(test.getParameter("username"));
//		System.out.println(test.getParameter("password"));
//		System.out.println(test.getParameter("login"));
//		
//	}
	
	}
}
