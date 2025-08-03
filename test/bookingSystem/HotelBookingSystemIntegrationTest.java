package bookingSystem;

import junitparams.JUnitParamsRunner;
import junitparams.Parameters;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;


@RunWith(JUnitParamsRunner.class)
public class HotelBookingSystemIntegrationTest {
	
    @Test
    @Parameters(method="parametersForTestSetBookingAndCancelBookingValid")
    public void testSetBookingAndCancelBookingValid(User user, int bookQuantity, int vip, int deluxe, int standard, boolean expectedExclRewardAfterBooking, boolean expectedBookingStatusAfterBooking, boolean expectedBookingStatusAfterCancel){

        Room roomMock = mock(Room.class);
        WaitingList waitingList = new WaitingList();
        Printer printerMock = mock(Printer.class);

        when(roomMock.checkRoom("vip")).thenReturn(vip);
        when(roomMock.checkRoom("deluxe")).thenReturn(deluxe);
        when(roomMock.checkRoom("standard")).thenReturn(standard);

        Booking booking = new Booking(user, roomMock, waitingList, printerMock);
        booking.setBooking(user, bookQuantity);
        
        // if user has booked rooms
        if(user.getBookingStatus()) {
            // to check if the member's exclusive reward is redeemed
            assertEquals(expectedExclRewardAfterBooking, user.getExclReward());
            
            // to check if the user booking status is updated
            assertEquals(expectedBookingStatusAfterBooking, user.getBookingStatus());
        }else {
        	// check if user is assigned into waiting list when room is not enough for his booking
        	assertTrue(waitingList.getWaiting(user.getMemberType()).contains(user.getName()));
        }
        	
        booking.cancelBooking(user, waitingList);
        
        // to check if the user booking status is updated
        assertEquals(expectedBookingStatusAfterCancel, user.getBookingStatus());
        
        // to ensure the user is not in waiting list after cancel booking
    	assertFalse(waitingList.getWaiting(user.getMemberType()).contains(user.getName()));

    }
    

    private Object[] parametersForTestSetBookingAndCancelBookingValid() {
    	
    	return new Object[] {
            new Object[] {new User("Jk", "vip", false, true), 1, 1, 0, 0, false, true, false},
            new Object[] {new User("Jk", "vip", false, true), 1, 0, 1, 0, false, true, false},
            new Object[] {new User("Jk", "vip", false, true), 1, 0, 0, 1, false, true, false},
            new Object[] {new User("Jk", "vip", false, true), 2, 2, 0, 0, false, true, false},
            new Object[] {new User("Jk", "vip", false, true), 2, 0, 2, 0, false, true, false},
            new Object[] {new User("Jk", "vip", false, true), 2, 0, 0, 2, false, true, false},
            new Object[] {new User("Jk", "vip", false, true), 2, 1, 1, 0, false, true, false},
            new Object[] {new User("Jk", "vip", false, true), 2, 0, 1, 1, false, true, false},
            new Object[] {new User("Jk", "vip", false, true), 2, 1, 0, 1, false, true, false},
            new Object[] {new User("Jk", "vip", false, true), 3, 3, 0, 0, false, true, false},
            new Object[] {new User("Jk", "vip", false, true), 3, 0, 3, 0, false, true, false},
            new Object[] {new User("Jk", "vip", false, true), 3, 0, 0, 3, false, true, false},
            new Object[] {new User("Jk", "vip", false, true), 3, 1, 2, 0, false, true, false},
            new Object[] {new User("Jk", "vip", false, true), 3, 1, 0, 2, false, true, false},
            new Object[] {new User("Jk", "vip", false, true), 3, 0, 1, 2, false, true, false},
            new Object[] {new User("Jk", "vip", false, true), 3, 1, 1, 1, false, true, false},
            new Object[] {new User("enzu", "member", false, false), 1, 1, 0, 1, false, true, false},
            new Object[] {new User("enzu", "member", false, false), 1, 1, 1, 0, false, true, false},
            new Object[] {new User("enzu", "member", false, false), 2, 1, 0, 2, false, true, false},
            new Object[] {new User("enzu", "member", false, false), 2, 1, 1, 1, false, true, false},
            new Object[] {new User("enzu", "member", false, false), 2, 1, 2, 0, false, true, false},
            new Object[] {new User("ben", "member", true, false), 1, 0, 0, 1, true, true, false},
            new Object[] {new User("ben", "member", true, false), 1, 0, 1, 0, true, true, false},
            new Object[] {new User("ben", "member", true, false), 1, 1, 0, 0, false, true, false},
            new Object[] {new User("ben", "member", true, false), 2, 0, 0, 2, true, true, false},
            new Object[] {new User("ben", "member", true, false), 2, 0, 2, 0, true, true, false},
            new Object[] {new User("ben", "member", true, false), 2, 1, 1, 0, false, true, false},
            new Object[] {new User("ben", "member", true, false), 2, 1, 0, 1, false, true, false},
            new Object[] {new User("ben", "member", true, false), 2, 0, 1, 1, true, true, false},
            new Object[] {new User("felix", "nonMember", false, true), 1, 0, 0, 1, false, true, false}
    };
    }
}
// return new Object[] {
//     new Object[] {new User("Jk", "vip", false, true), 1, 1, 0, 0, false, true, new ArrayList<String>(Arrays.asList("vip"))},
//     new Object[] {new User("Jk", "vip", false, true), 1, 0, 1, 0, false, true, new ArrayList<String>(Arrays.asList("deluxe"))},
//     new Object[] {new User("Jk", "vip", false, true), 1, 0, 0, 1, false, true, new ArrayList<String>(Arrays.asList("standard"))},
//     new Object[] {new User("Jk", "vip", false, true), 2, 2, 0, 0, false, true, new ArrayList<String>(Arrays.asList("vip","vip"))},
//     new Object[] {new User("Jk", "vip", false, true), 2, 0, 2, 0, false, true, new ArrayList<String>(Arrays.asList("deluxe","deluxe"))},
//     new Object[] {new User("Jk", "vip", false, true), 2, 0, 0, 2, false, true, new ArrayList<String>(Arrays.asList("standard","standard"))},
//     new Object[] {new User("Jk", "vip", false, true), 2, 1, 1, 0, false, true, new ArrayList<String>(Arrays.asList("vip","deluxe"))},
//     new Object[] {new User("Jk", "vip", false, true), 2, 0, 1, 1, false, true, new ArrayList<String>(Arrays.asList("deluxe","standard"))},
//     new Object[] {new User("Jk", "vip", false, true), 2, 1, 0, 1, false, true, new ArrayList<String>(Arrays.asList("vip","standard"))},
//     new Object[] {new User("Jk", "vip", false, true), 3, 3, 0, 0, false, true, new ArrayList<String>(Arrays.asList("vip","vip","vip"))},
//     new Object[] {new User("Jk", "vip", false, true), 3, 0, 3, 0, false, true, new ArrayList<String>(Arrays.asList("deluxe","deluxe","deluxe"))},
//     new Object[] {new User("Jk", "vip", false, true), 3, 0, 0, 3, false, true, new ArrayList<String>(Arrays.asList("standard","standard","standard"))},
//     new Object[] {new User("Jk", "vip", false, true), 3, 1, 2, 0, false, true, new ArrayList<String>(Arrays.asList("vip","deluxe","deluxe"))},
//     new Object[] {new User("Jk", "vip", false, true), 3, 1, 0, 2, false, true, new ArrayList<String>(Arrays.asList("vip","standard","standard"))},
//     new Object[] {new User("Jk", "vip", false, true), 3, 0, 1, 2, false, true, new ArrayList<String>(Arrays.asList("deluxe","standard","standard"))},
//     new Object[] {new User("Jk", "vip", false, true), 3, 1, 1, 1, false, true, new ArrayList<String>(Arrays.asList("vip","deluxe","standard"))},
//     new Object[] {new User("enzu", "member", false, false), 1, 1, 0, 1, false, true, new ArrayList<String>(Arrays.asList("standard"))},
//     new Object[] {new User("enzu", "member", false, false), 1, 1, 1, 0, false, true, new ArrayList<String>(Arrays.asList("deluxe"))},
//     new Object[] {new User("enzu", "member", false, false), 2, 1, 0, 2, false, true, new ArrayList<String>(Arrays.asList("standard","standard"))},
//     new Object[] {new User("enzu", "member", false, false), 2, 1, 1, 1, false, true, new ArrayList<String>(Arrays.asList("deluxe","standard"))},
//     new Object[] {new User("enzu", "member", false, false), 2, 1, 2, 0, false, true, new ArrayList<String>(Arrays.asList("deluxe","deluxe"))},
//     new Object[] {new User("ben", "member", true, false), 1, 0, 0, 1, true, true, new ArrayList<String>(Arrays.asList("standard"))},
//     new Object[] {new User("ben", "member", true, false), 1, 0, 1, 0, true, true, new ArrayList<String>(Arrays.asList("deluxe"))},
//     new Object[] {new User("ben", "member", true, false), 1, 1, 0, 0, false, true, new ArrayList<String>(Arrays.asList("vip"))},
//     new Object[] {new User("ben", "member", true, false), 2, 0, 0, 2, true, true, new ArrayList<String>(Arrays.asList("standard","standard"))},
//     new Object[] {new User("ben", "member", true, false), 2, 0, 2, 0, true, true, new ArrayList<String>(Arrays.asList("deluxe","deluxe"))},
//     new Object[] {new User("ben", "member", true, false), 2, 1, 1, 0, false, true, new ArrayList<String>(Arrays.asList("deluxe","vip"))},
//     new Object[] {new User("ben", "member", true, false), 2, 1, 0, 1, false, true, new ArrayList<String>(Arrays.asList("standard","vip"))},
//     new Object[] {new User("ben", "member", true, false), 2, 0, 1, 1, true, true, new ArrayList<String>(Arrays.asList("deluxe","standard"))},
//     new Object[] {new User("felix", "nonMember", false, true), 1, 0, 0, 1, false, true, new ArrayList<String>(Arrays.asList("standard"))}
// };