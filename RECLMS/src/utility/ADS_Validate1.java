package utility;


public class ADS_Validate1
{
  public String Validate(String uid, String pass, String ads_server)
    throws AuthenticationException, NamingException
  {
   return "Y";
  }
  
  
  public static void main(String args[]) {
	  ADS_Validate1 aDS_Validate=new ADS_Validate1();
	  try {

		System.out.println(aDS_Validate.Validate("1953","Disable@1234","172.28.39.10"));
	} catch (NamingException e) {
	
		e.printStackTrace();
	}
  }
  
  
  
  
}