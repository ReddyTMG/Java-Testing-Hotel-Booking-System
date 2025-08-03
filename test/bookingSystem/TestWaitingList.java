package bookingSystem;
import junitparams.JUnitParamsRunner;
import junitparams.Parameters;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.awt.desktop.UserSessionEvent;
import java.util.List;

import static org.junit.Assert.*;

@RunWith(JUnitParamsRunner.class)
public class TestWaitingList {
    WaitingList wl= new WaitingList();
    Room room = new Room();
    User user = new User();

    @Test
    @Parameters(method="parametersForTestAddWaitingInvalid")
    public void testAddWaitingInvalid(String name, String memberType) {
    	
        assertThrows(IllegalArgumentException.class, () -> wl.addWaiting(new User(name,memberType)));
    }
    
    private Object[] parametersForTestAddWaitingInvalid() {
    	
    	return new Object[] {
    			new Object[] {"name","invalid"},
    			new Object[] {"",""},
    			new Object[] {null,null}
    	};
    }

    @Test
    @Parameters(method = "parametersForTestGetWaitingValid")
    public void testGetWaitingValid(String memberType, String name, String[] ER) {
        User user = new User(memberType, name);
        wl.addWaiting(user);
        String[] AR = wl.getWaiting(memberType).toArray(new String[0]);
        assertArrayEquals(ER, AR);
    }

    private Object[] parametersForTestGetWaitingValid(){
    	ReadFile.loadUsers();
    	
    	User user1 = ReadFile.users.get(0);
    	User user2 = ReadFile.users.get(1);
    	User user3 = ReadFile.users.get(2);
    	User user4 = ReadFile.users.get(3);
    	
        return new Object[]{
                new Object[]{user1.getMemberType(),user1.getName(), new String[]{"Jk"}},
                new Object[]{user2.getMemberType(),user2.getName(), new String[]{"ben"}},
                new Object[]{user3.getMemberType(),user3.getName(), new String[]{"enzu"}},
                new Object[]{user4.getMemberType(),user4.getName(), new String[] {"felix"}}
        };
    }


    @Test
    @Parameters
    public void testGetWaitingInvalidMemberType(String memberType) {
        assertThrows(IllegalArgumentException.class, () -> wl.getWaiting(memberType));
    }
    
    private Object[] parametersForTestGetWaitingInvalidMemberType() {
    	return new Object[] {
    			new Object[] {null},
    			new Object[] {""},
    			new Object[] {"invalid"}
    	};
    }

    @Test
    @Parameters (method = "parametersForTestRemoveWaitingValid")
    public void testRemoveWaitingValid(String memberType, String userName, String[] ER) {
        User user = new User(memberType, userName);
        wl.addWaiting(user);
        wl.removeWaiting(memberType, user);
        String[] waitingList = wl.getWaiting(memberType).toArray(new String[0]);
        assertArrayEquals(ER, waitingList);
    }

    private Object[] parametersForTestRemoveWaitingValid(){
        return new Object[]{
                new Object[]{"vip", "Ali", new String[]{}},
                new Object[]{"member", "Budi", new String[]{}},
                new Object[]{"nonMember", "Chandra", new String[]{}}
        };
    }

    @Test(expected=IllegalArgumentException.class)
    @Parameters({
            ", Ali",
            ", Budi",
            ", Chandra"
    })
    public void testRemoveWaitingInvalid(String memberType, String userName) {
        wl.addWaiting(new User(memberType, userName));
        wl.removeWaiting(memberType, new User(userName));
    }
}
