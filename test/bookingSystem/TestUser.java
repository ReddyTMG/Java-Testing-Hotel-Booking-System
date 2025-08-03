package bookingSystem;
import junitparams.JUnitParamsRunner;
import junitparams.Parameters;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static junitparams.JUnitParamsRunner.$;

@RunWith(JUnitParamsRunner.class)
public class TestUser {
    User user = new User();

    @Test
    public void testGetAndSetNameValid(){
        String expResult = "James";
        user.setName(expResult);
        assertEquals("Test user.getName",expResult, user.getName());
    }
    
    @Test(expected=IllegalArgumentException.class)
    @Parameters
    public void testSetNameInvalid(String name){
        user.setName(name);
    }
    
    private Object[] parametersForTestSetNameInvalid() {
    	return new Object[] {
    		new Object[] {""},
    		new Object[] {null}
    	};
    }
    
    @Test
    @Parameters({"vip", "member", "nonMember"})
    public void testGetAndSetMemberType(String memberType){
        user.setMemberType(memberType);
        assertEquals("Test user.getMemberType", memberType, user.getMemberType());
    }

    @Test(expected=IllegalArgumentException.class)
    @Parameters
    public void testSetMemberTypeInvalid(String memberType){
        user.setMemberType(memberType);
    }
    
    private Object[] parametersForTestSetMemberTypeInvalid() {
    	return new Object[] {
    		new Object[] {""},
    		new Object[] {null},
    		new Object[] {"Normal"}
    	};
    }
    
    @Test
    @Parameters({"true","false"})
    public void testGetAndSetExclReward(boolean exclReward){
        user.setExclReward(exclReward);
        assertEquals("Test user.getExclReward",exclReward, user.getExclReward());
    }
    
    @Test
    @Parameters({"true","false"})
    public void testGetAndSetBookingStatus(boolean bookingStatus) {
    	user.setBookingStatus(bookingStatus);
    	assertEquals("Test user.getBookingStatus & user.setBookingStatus", bookingStatus, user.getBookingStatus());
    }

}
