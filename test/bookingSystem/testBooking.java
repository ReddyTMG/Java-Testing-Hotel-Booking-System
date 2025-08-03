package bookingSystem;

import junitparams.JUnitParamsRunner;
import junitparams.Parameters;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static junitparams.JUnitParamsRunner.$;

@RunWith(JUnitParamsRunner.class)
public class testBooking {
	
//	User vip = new User("Jk", "vip", false, false);
//	User member = new User("ben", "member", true, false);
//	User member2 = new User("enzu", "member", false, false);
//	User nonMember = new User("felix", "nonMember", false, false);
	
	User vipBooked = new User("Jk", "vip", false, true);
	User memberBooked = new User("ben", "member", true, true);
	User member2Booked = new User("enzu", "member", false, true);
	User nonMemberBooked = new User("felix", "nonMember", false, true);
	
    @Test
    @Parameters(method="parametersForTestSetBookingValid")
    public void testSetBookingValid(String name, String memberType, boolean exclReward, boolean bookingStatus, int bookQuantity, int vip, int deluxe, int standard, boolean expectedExclReward, boolean expectedBookingStatus, ArrayList<String> roomType){
    	User userMock = mock(User.class);
        Room roomMock = mock(Room.class);
        WaitingList wMock = mock(WaitingList.class);
        Printer printerMock = mock(Printer.class);

        when(userMock.getName()).thenReturn(name);
        when(userMock.getMemberType()).thenReturn(memberType);
        when(userMock.getExclReward()).thenReturn(exclReward);
        when(userMock.getBookingStatus()).thenReturn(bookingStatus);
        
        when(roomMock.checkRoom("vip")).thenReturn(vip);
        when(roomMock.checkRoom("deluxe")).thenReturn(deluxe);
        when(roomMock.checkRoom("standard")).thenReturn(standard);

        Booking booking = new Booking(userMock, roomMock, wMock, printerMock);
        booking.setBooking(userMock, bookQuantity);
        // to check if the user is never being added into waiting list
        verify(wMock,never()).addWaiting(userMock);
        
        // to check if the printer is being invoked once
        verify(printerMock,times(1)).printInfo(userMock.getName(), userMock.getMemberType(), roomType);

        // to check if the set booking status is invoked
        verify(userMock,times(1)).setBookingStatus(expectedBookingStatus);
        if(memberType.equals("member") && exclReward == true && (deluxe + standard == 0)){
            // to check if the member's exclusive reward is redeemed
            verify(userMock,times(1)).setExclReward(expectedExclReward);
        }
            
    }

    private Object[] parametersForTestSetBookingValid() {
    	
    	return new Object[] {
                new Object[] {new User("Jk", "vip", false, true), 1, 1, 0, 0, false, true, new ArrayList<String>(Arrays.asList("vip"))},
                new Object[] {new User("Jk", "vip", false, true), 1, 0, 1, 0, false, true, new ArrayList<String>(Arrays.asList("deluxe"))},
                new Object[] {new User("Jk", "vip", false, true), 1, 0, 0, 1, false, true, new ArrayList<String>(Arrays.asList("standard"))},
                new Object[] {new User("Jk", "vip", false, true), 2, 2, 0, 0, false, true, new ArrayList<String>(Arrays.asList("vip","vip"))},
                new Object[] {new User("Jk", "vip", false, true), 2, 0, 2, 0, false, true, new ArrayList<String>(Arrays.asList("deluxe","deluxe"))},
                new Object[] {new User("Jk", "vip", false, true), 2, 0, 0, 2, false, true, new ArrayList<String>(Arrays.asList("standard","standard"))},
                new Object[] {new User("Jk", "vip", false, true), 2, 1, 1, 0, false, true, new ArrayList<String>(Arrays.asList("vip","deluxe"))},
                new Object[] {new User("Jk", "vip", false, true), 2, 0, 1, 1, false, true, new ArrayList<String>(Arrays.asList("deluxe","standard"))},
                new Object[] {new User("Jk", "vip", false, true), 2, 1, 0, 1, false, true, new ArrayList<String>(Arrays.asList("vip","standard"))},
                new Object[] {new User("Jk", "vip", false, true), 3, 3, 0, 0, false, true, new ArrayList<String>(Arrays.asList("vip","vip","vip"))},
                new Object[] {new User("Jk", "vip", false, true), 3, 0, 3, 0, false, true, new ArrayList<String>(Arrays.asList("deluxe","deluxe","deluxe"))},
                new Object[] {new User("Jk", "vip", false, true), 3, 0, 0, 3, false, true, new ArrayList<String>(Arrays.asList("standard","standard","standard"))},
                new Object[] {new User("Jk", "vip", false, true), 3, 1, 2, 0, false, true, new ArrayList<String>(Arrays.asList("vip","deluxe","deluxe"))},
                new Object[] {new User("Jk", "vip", false, true), 3, 1, 0, 2, false, true, new ArrayList<String>(Arrays.asList("vip","standard","standard"))},
                new Object[] {new User("Jk", "vip", false, true), 3, 0, 1, 2, false, true, new ArrayList<String>(Arrays.asList("deluxe","standard","standard"))},
                new Object[] {new User("Jk", "vip", false, true), 3, 1, 1, 1, false, true, new ArrayList<String>(Arrays.asList("vip","deluxe","standard"))},
                new Object[] {new User("enzu", "member", false, false), 1, 1, 0, 1, false, true, new ArrayList<String>(Arrays.asList("standard"))},
                new Object[] {new User("enzu", "member", false, false), 1, 1, 1, 0, false, true, new ArrayList<String>(Arrays.asList("deluxe"))},
                new Object[] {new User("enzu", "member", false, false), 2, 1, 0, 2, false, true, new ArrayList<String>(Arrays.asList("standard","standard"))},
                new Object[] {new User("enzu", "member", false, false), 2, 1, 1, 1, false, true, new ArrayList<String>(Arrays.asList("deluxe","standard"))},
                new Object[] {new User("enzu", "member", false, false), 2, 1, 2, 0, false, true, new ArrayList<String>(Arrays.asList("deluxe","deluxe"))},
                new Object[] {new User("ben", "member", true, false), 1, 0, 0, 1, true, true, new ArrayList<String>(Arrays.asList("standard"))},
                new Object[] {new User("ben", "member", true, false), 1, 0, 1, 0, true, true, new ArrayList<String>(Arrays.asList("deluxe"))},
                new Object[] {new User("ben", "member", true, false), 1, 1, 0, 0, false, true, new ArrayList<String>(Arrays.asList("vip"))},
                new Object[] {new User("ben", "member", true, false), 2, 0, 0, 2, true, true, new ArrayList<String>(Arrays.asList("standard","standard"))},
                new Object[] {new User("ben", "member", true, false), 2, 0, 2, 0, true, true, new ArrayList<String>(Arrays.asList("deluxe","deluxe"))},
                new Object[] {new User("ben", "member", true, false), 2, 1, 1, 0, false, true, new ArrayList<String>(Arrays.asList("deluxe","vip"))},
                new Object[] {new User("ben", "member", true, false), 2, 1, 0, 1, false, true, new ArrayList<String>(Arrays.asList("standard","vip"))},
                new Object[] {new User("ben", "member", true, false), 2, 0, 1, 1, true, true, new ArrayList<String>(Arrays.asList("deluxe","standard"))},
                new Object[] {new User("felix", "nonMember", false, true), 1, 0, 0, 1, false, true, new ArrayList<String>(Arrays.asList("standard"))}
        };
    }
    
   @Test(expected=IllegalArgumentException.class)
   @Parameters(method="parametersFortestSetBookingInvalid")
   public void testSetBookingInvalid(User user, int bookQuantity, int vip, int deluxe, int standard){

       Room roomMock = mock(Room.class);
       WaitingList wMock = mock(WaitingList.class);
       Printer printerMock = mock(Printer.class);

       when(roomMock.checkRoom("vip")).thenReturn(vip);
       when(roomMock.checkRoom("deluxe")).thenReturn(deluxe);
       when(roomMock.checkRoom("standard")).thenReturn(standard);

       Booking booking = new Booking(user, roomMock, wMock, printerMock);
       booking.setBooking(user, bookQuantity);
   }

   private Object[] parametersFortestSetBookingInvalid() {
   	return new Object[] {
   			//when book quantity is exceeded than they can book 
               new Object[] {new User("Jk", "vip", false, true), 4, 2, 1, 1},
               new Object[] {new User("Jk", "vip", false, true), 0, 2, 1, 1},
               new Object[] {new User("Jk", "vip", false, true), -1, 2, 1, 1},
               new Object[] {new User("enzu", "member", false, false), 3, 2, 1, 1},
               new Object[] {new User("enzu", "member", false, false), 0, 2, 1, 1},
               new Object[] {new User("enzu", "member", false, false), -1, 2, 1, 1},
               new Object[] {new User("felix", "nonMember", false, true), 2, 1, 0, 1},
               new Object[] {new User("felix", "nonMember", false, true), 0, 1, 0, 1},
               new Object[] {new User("felix", "nonMember", false, true), -1, 1, 0, 1}
       };
   }
   
   @Test(expected=NullPointerException.class)
   @Parameters(method="parametersFortestSetBookingInvalidNull")
   public void testSetBookingInvalidNull(User user, int bookQuantity, int vip, int deluxe, int standard){

       Room roomMock = mock(Room.class);
       WaitingList wMock = mock(WaitingList.class);
       Printer printerMock = mock(Printer.class);

       when(roomMock.checkRoom("vip")).thenReturn(vip);
       when(roomMock.checkRoom("deluxe")).thenReturn(deluxe);
       when(roomMock.checkRoom("standard")).thenReturn(standard);

       Booking booking = new Booking(user, roomMock, wMock, printerMock);
       booking.setBooking(user, bookQuantity);
   }

   private Object[] parametersFortestSetBookingInvalidNull() {
   	return new Object[] {
               new Object[] {null, 3, 1, 1, 1},
               new Object[] {null, 2, 1, 1, 1},
               new Object[] {null, 1, 1, 1, 1}
       };
   }
   
   @Test
   @Parameters
   public void testSetBookingAddWaitingListValid(String name,String memberType, int bookQuantity, int vip, int deluxe, int standard){
       User userMock = mock(User.class);
       Room roomMock = mock(Room.class);
       Printer printerMock = mock(Printer.class);
       WaitingList waitingList = new WaitingList();
       
       when(userMock.getMemberType()).thenReturn(memberType);
       when(userMock.getName()).thenReturn(name);

       when(roomMock.checkRoom("vip")).thenReturn(vip);
       when(roomMock.checkRoom("deluxe")).thenReturn(deluxe);
       when(roomMock.checkRoom("standard")).thenReturn(standard);
       
       Booking booking = new Booking(userMock,roomMock, waitingList, printerMock);
       booking.setBooking(userMock, bookQuantity);
       
       verify(userMock,never()).setBookingStatus(anyBoolean());
       verify(userMock,never()).setExclReward(anyBoolean());
       
       verify(printerMock,never()).printInfo(anyString(), anyString(), any());
       
       assertTrue(waitingList.getWaiting(userMock.getMemberType()).contains(userMock.getName()));
   }
   
 	private Object[] parametersForTestSetBookingAddWaitingListValid() {
 		return new Object[] {
 		        new Object[] {"jk1", "vip", 3, 0, 0, 0},
 		        new Object[] {"jk2", "vip", 3, 0, 1, 1},
 		        new Object[] {"jk3", "vip", 3, 1, 1, 0},
 		        new Object[] {"ben1", "member", 2, 0, 0, 0},
 		        new Object[] {"ben2", "member", 2, 0, 1, 0},
 				new Object[] {"enzu1", "member", 2, 1, 0, 0},
 		        new Object[] {"enzu2", "member", 2, 0, 1, 0},
 		        new Object[] {"enzu3", "member", 2, 0, 0, 1},
 		        new Object[] {"enzu4", "nonMember", 1, 0, 0, 0},
 		        new Object[] {"felix", "nonMember", 1, 0, 0, 0}
 		};
 	}
   @Test(expected=NullPointerException.class)
   @Parameters(method="parameterForTestSetBookingAddWaitingListInvalidNull")
   public void testSetBookingAddWaitingListInvalidNull(int bookQuantity, WaitingList waitingList){
       User userMock = mock(User.class);
       Room roomMock = mock(Room.class);
       Printer printerMock = mock(Printer.class);
       
       Booking booking = new Booking(userMock,roomMock, waitingList, printerMock);
       booking.setBooking(userMock, bookQuantity);
 	}
   private Object[] parameterForTestSetBookingAddWaitingListInvalidNull() {
   	return new Object[] {
   		new Object[] {3, null}
   		};
   }
 	// to check if the user's booking status correctly updated
    @Test
    @Parameters(method="parametersForTestCancelBookingValidV1")
    public void testCancelBookingValidV1(User user, List<String> waitingList){

        WaitingList wMock = mock(WaitingList.class);
        
        when(wMock.getWaiting(user.getMemberType())).thenReturn(waitingList);
        
        boolean bookingStatus = user.getBookingStatus();
        
        Booking booking = new Booking(user);

        booking.cancelBooking(user, wMock);
            
        assertFalse(user.getBookingStatus());
        // if user did not book room, check if he is removed from the waiting list
        if(!bookingStatus) {
            verify(wMock).removeWaiting(user.getMemberType(), user);
        }

    }
   
   private Object[] parametersForTestCancelBookingValidV1() {
   	return $ (
   			// when user is added into waiting list
   			$(new User("enzu", "member", false, false), new ArrayList<String> (Arrays.asList("enzu"))),
   			$(new User("Jk", "vip", false, false), new ArrayList<String> (Arrays.asList("Jk"))),
    		$(new User("felix", "nonMember", false, false), new ArrayList<String> (Arrays.asList("felix"))),
   			// when user has booked rooms
   			$(member2Booked, new ArrayList<String> ()),
   			$(vipBooked, new ArrayList<String> ()),
    		$(nonMemberBooked, new ArrayList<String> ())
   		);
   }
   
   @Test(expected=IllegalArgumentException.class)
   @Parameters(method="parametersForTestCancelBookingInvalidV1")
   public void testCancelBookingInvalidV1(User user){

       WaitingList wMock = mock(WaitingList.class);
       
   	when(wMock.getWaiting(anyString())).thenReturn(new ArrayList<String> ());
   	
   	Booking booking = new Booking(user);

   	booking.cancelBooking(user, wMock);

   }
   
   private Object[] parametersForTestCancelBookingInvalidV1() {
   	return $ (
   			//when the user is not in waiting list and did not book any room
	   			$(new User("ben", "member", true, false)),
	   			$(new User("Jk", "vip", false, false)),
	    		$(new User("felix", "nonMember", false, false))
   		);
   }
   // to check if the user is inside waiting list and has booked room at the same time
   @Test(expected=IllegalArgumentException.class)
   @Parameters(method="parametersForTestCancelBookingInvalidV1_V2")
   public void testCancelBookingInvalidV1_V2(User user,  List<String> waitingList){

       WaitingList wMock = mock(WaitingList.class);
       
       when(wMock.getWaiting(user.getMemberType())).thenReturn(waitingList);
       
        Booking booking = new Booking(user);

        booking.cancelBooking(user, wMock);

   }
   
   private Object[] parametersForTestCancelBookingInvalidV1_V2() {
     	return $ (
   			// when user is inside waiting list and has booked room at the same time
   			$(member2Booked, new ArrayList<String> (Arrays.asList("enzu"))),
   			$(memberBooked, new ArrayList<String> (Arrays.asList("ben"))),
            $(vipBooked, new ArrayList<String> (Arrays.asList("Jk"))),
            $(nonMemberBooked, new ArrayList<String> (Arrays.asList("felix")))
   		);
   }
   
   @Test(expected=NullPointerException.class)
   @Parameters(method="parametersForTestCancelBookingInvalidV1Null")
   public void testCancelBookingInvalidV1Null(User user){

       WaitingList wMock = mock(WaitingList.class);
       
   	when(wMock.getWaiting(anyString())).thenReturn(new ArrayList<String> ());
   	
   	Booking booking = new Booking(user);

   	booking.cancelBooking(user, wMock);
   	
   }
   
   private Object[] parametersForTestCancelBookingInvalidV1Null() {
   	return new Object[] {
   		new Object[] {null}	
   	};
   }
   

 	@Test
   @Parameters(method="parametersForTestCancelBookingValidV2")
   public void testCancelBookingValidV2(String name, String memberType, int bookQuantity){
 		User userMock = mock(User.class);
 		Room roomMock = mock(Room.class);
 		WaitingList waitingList = new WaitingList();
 		
 		when(roomMock.checkRoom(anyString())).thenReturn(0);
 		
 		when(userMock.getName()).thenReturn(name);
       when(userMock.getBookingStatus()).thenReturn(false);
       when(userMock.getMemberType()).thenReturn(memberType);
      
   	Booking booking = new Booking(userMock, roomMock, waitingList);

   	booking.setBooking(userMock, bookQuantity);
       
       verify(userMock,never()).setBookingStatus(anyBoolean());
       verify(userMock,never()).setExclReward(anyBoolean());
   	
   	booking.cancelBooking(userMock, waitingList);
   	
   	assertFalse(waitingList.getWaiting(memberType).contains(userMock.getName()));
   	
   }
   
   private Object[] parametersForTestCancelBookingValidV2() {
   	return $ (
   			$("ben", "vip", 1),
   			$("ben1", "member", 2),
   			$("ben2", "nonMember", 1),
   			$("ben3", "vip", 2)
   			
   		);
   }
   
 	@Test(expected=IllegalArgumentException.class)
   @Parameters(method="parametersForTestCancelBookingInvalidV2")
   public void testCancelBookingInvalidV2(WaitingList waitingList, String name, String memberType, boolean bookingStatus, int bookQuantity){
 		User userMock = mock(User.class);
 		Room roomMock = mock(Room.class);
 		
 		when(roomMock.checkRoom(anyString())).thenReturn(0);
 		
 		when(userMock.getName()).thenReturn(name);
       when(userMock.getBookingStatus()).thenReturn(bookingStatus);
       when(userMock.getMemberType()).thenReturn(memberType);
      
   	Booking booking = new Booking(userMock, roomMock, waitingList);

   	booking.setBooking(userMock, bookQuantity);
       
       verify(userMock,never()).setBookingStatus(anyBoolean());
       verify(userMock,never()).setExclReward(anyBoolean());
   	
   	booking.cancelBooking(userMock, waitingList);
   }
   
   private Object[] parametersForTestCancelBookingInvalidV2() {
   	return new Object[] {
   		new Object[] {new WaitingList(), "ben", "vip", true, 1}	,
   		new Object[] {new WaitingList(), "ben1", "member", true, 2},
   		new Object[] {new WaitingList(), "ben2", "nonMember", true, 1}
   	};
   }
   
 	@Test(expected=NullPointerException.class)
   @Parameters(method="parametersForTestCancelBookingInvalidV2Null")
   public void testCancelBookingInvalidV2Null(WaitingList waitingList, String name, String memberType, boolean bookingStatus, int bookQuantity){
 		User userMock = mock(User.class);
 		Room roomMock = mock(Room.class);
 		
 		when(roomMock.checkRoom(anyString())).thenReturn(0);
 		
 		when(userMock.getName()).thenReturn(name);
       when(userMock.getBookingStatus()).thenReturn(bookingStatus);
       when(userMock.getMemberType()).thenReturn(memberType);
      
   	Booking booking = new Booking(userMock, roomMock, waitingList);

   	
   	booking.setBooking(userMock, bookQuantity);
       
       verify(userMock,never()).setBookingStatus(anyBoolean());
       verify(userMock,never()).setExclReward(anyBoolean());
   	
   	booking.cancelBooking(userMock, waitingList);
   }
   
   private Object[] parametersForTestCancelBookingInvalidV2Null() {
   	return new Object[] {
   		new Object[] {null, "ben2", "nonMember", true, 1}
   	};
   }
}
