import java.util.*;
class Burgershop{
	 public static final int burgerPrice=500;
	 
	 public static String[] OrderIdArray=new String[]{"B0001","B0002","B0003","B0004","B0005"};
	 public static String[] customerNameArray=new String[]{"Oshadha","Anushka","Chamudh","Oshadha","Saranga"};
	 public static String[] customerIdArray=new String[]{"0766315988","0703168271","0775325684","0766315988","0776553970"};
	 public static int[] TotalPrice=new int[]{1000,2000,500,1500,5000};
	 public static int[] OrderStatusArray=new int[]{0,2,0,1,0};
	 
	 public static int Preparing=0;
	 public static int Delivered=1;
	 public static int Cancle=2;
	 
	 public static void exit(){
		clearConsole();
		System.out.println("\n\t\tYou left the program...\n");
		System.exit(0);
}

	 
public final static void clearConsole() {
	try {
		final String os = System.getProperty("os.name");
        if (os.contains("Windows")) {
			new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
		}else {
			System.out.print("\033[H\033[2J");
            System.out.flush();
		}
	}catch (final Exception e) {
		e.printStackTrace();
	}
}

public static int OrderIdCheck(String checkID){
	String checkId=checkID;
	for(int i=0;i<OrderIdArray.length;i++){
		if( checkId.equalsIgnoreCase(OrderIdArray[i])){
			return i;
		}
	}
	return -1;
} 
 


 public static int indexCheck(String checkID){
	 String checkId=checkID;

	 for(int i=0;i<OrderIdArray.length;i++){
		  
		if(OrderIdArray[i]==checkId){
		return i;
		}
	  }
	  return -1;
 }
 
  public static int totalPrice(){
	 int  totalPrice=0;
	  for(int i=0;i<customerIdArray.length;i++){
		  totalPrice+=TotalPrice[i];
		  
		  for(int j=0;j<customerIdArray.length;j++){
			  
			  if(customerIdArray[j]==customerIdArray[i]){
				 totalPrice+= TotalPrice[j];	  
			  }  
		  }
	  return totalPrice;
		  
  }
  return totalPrice;
}
	 
 

 public static void extendArrays(){
	 String[] tempOrderIdArray=new String[OrderIdArray.length+1];
	 String[] tempcustomerNameArray=new String[customerNameArray.length+1];
	 String[] tempcustomerIdArray=new String[customerIdArray.length+1];
	 int[] tempTotalPrice=new int[TotalPrice.length+1];
	 int[] tempOrderStatusArray=new int[OrderStatusArray.length+1];
	 
	 for(int i=0;i<OrderIdArray.length;i++){
		 
	  tempOrderIdArray[i]=OrderIdArray[i];
	  tempcustomerNameArray[i]=customerNameArray[i];
	  tempcustomerIdArray[i]=customerIdArray[i];
	  tempTotalPrice[i]=TotalPrice[i];
	  tempOrderStatusArray[i]=OrderStatusArray[i];
	 }
	 OrderIdArray=tempOrderIdArray;
	 customerNameArray=tempcustomerNameArray;
	 customerIdArray=tempcustomerIdArray;
	 TotalPrice=tempTotalPrice;
	 OrderStatusArray=tempOrderStatusArray;
 }


 public static String generateOrderId(){
	 String lastOrderId=OrderIdArray[OrderIdArray.length-1];
	 int orderIDNO=Integer.parseInt(lastOrderId.substring(1));
	 String newOrderId=String.format("B%04d",+orderIDNO+1);
	 return newOrderId; 
 }
 
 public static String Namecheck(String customerId){
	 
	 for(int i=0;i<customerIdArray.length;i++){
		 if(customerIdArray[i]==customerId){
			 return customerNameArray[i];
		 }
	 }
	 
	 return " ";
 }

public static void main(String args[]){
	Scanner input=new Scanner(System.in);
	
	L1:do{
		System.out.println("---------------------------------------------------------");
		System.out.println("|\t\t\tiHungry Burger\t\t\t|");
		System.out.println("---------------------------------------------------------");
		System.out.println();
		System.out.printf("%-24s%-24s\n","[1]Place Order","[2]Search Best Customer");
		System.out.printf("%-24s%-24s\n","[3]Search Order","[4]Search Customer");
		System.out.printf("%-24s%-24s\n","[5]View Order","[6]Update Order Details");
		System.out.printf("%-24s%-24s\n","[7]Exit","");
		System.out.println();
		
		System.out.print("Enter an option to continue >");
		int choice1=input.nextInt();
		
		if(choice1<8){
			if(choice1==1){
				L3:do{
					clearConsole(); 
		            System.out.println("---------------------------------------------------------");
					System.out.println("|\t\t\tPLACE ORDER\t\t\t|");
					System.out.println("---------------------------------------------------------");
					System.out.println();
					
					String orderId=generateOrderId();
					System.out.println("ORDER ID "+orderId);
					System.out.println("==============");
					input.nextLine();
					String newCustomerId="";
		            L2:do{
						System.out.print("\n\nEnter Customer Id(phone number) :");
		                newCustomerId=input.nextLine();
		                if(newCustomerId.charAt(0)!='0' || newCustomerId.length()!=10){
							System.out.println("Invalid Phone number ... input Again....>");	
			                continue L2;
						}break;
					}while(true);

		            System.out.print("Enter Customer Name :");
					String newCustomerName=input.nextLine();
					System.out.print("Enter Burger Quantity -");
					int Qty=input.nextInt();
					System.out.print("Total Value -"+burgerPrice*Qty);
					System.out.println();
		            L4:do{
						System.out.print("\t\tAre you Confirm Order -");
		                char option=input.next().charAt(0);
		                if(option=='Y' || option=='y'){
							System.out.println("\n\tYour Order is enter to the System Successfully..... :");
			
			                extendArrays();
			                OrderIdArray[OrderIdArray.length-1]=orderId;
			                customerNameArray[customerNameArray.length-1]=newCustomerName;
	                        customerIdArray[customerIdArray.length-1]=newCustomerId;
	                        TotalPrice[TotalPrice.length-1]=burgerPrice*Qty;
	                        OrderStatusArray[OrderStatusArray.length-1]=0;
	                        System.out.println();
	                        L5:do{
								System.out.print("\nDo you want to place Another order (Y/N) :");
			                    char option1=input.next().charAt(0);
			                    if(option=='Y' || option1=='y'){
									continue L3;
								}else if(option1=='N' || option1=='n'){
									clearConsole();
									break L3;
								}else{
									System.out.print("Invalid Input... Please Try again :");
			                        continue L5;
								}
							}while(true);
						}else if(option=='N' || option=='n'){
							continue L1;
						}else{
							System.out.print("Invalid Input... Please Try again :");
			                continue L4;
						}
					}while(true);
				}while(true);
				
			}else if(choice1==2){
				clearConsole(); 
				L3:do{
					System.out.println("-----------------------------------------------------------------");
					System.out.println("|\t\t\tSEARCH BEST CUSTOMER\t\t\t|");
					System.out.println("-----------------------------------------------------------------");
					System.out.println();
					System.out.println("\n-------------------------------");
					System.out.println("Customer ID\tName\t Total");
					System.out.println("-------------------------------");
					 for(int i=0;i<customerNameArray.length;i++){
						 int total=0;
		                 for(int j=0;j<TotalPrice.length;j++){
							 if(customerNameArray[i]==customerNameArray[j]){
								 total+=TotalPrice[j];
							 }
						 }
						  System.out.printf("%-8s%-3s%-8s%-3s%-8s\n",customerIdArray[i],"",customerNameArray[i],"",TotalPrice[i]);
						  System.out.println("-------------------------------"); 
					 }
					 L5:do{System.out.print("\n\tDo you want to go back to main menu? (Y/N)>");
		                char option4=input.next().charAt(0);
						if(option4=='Y' || option4=='y'){
							clearConsole(); 
				            break L3;
						}else if(option4=='N' || option4=='n'){
							clearConsole(); 
				            continue L3;
						}else{
							System.out.print("Invalid Input... Please Try again :");
			                clearConsole(); 
			                continue L5;
						}
					}while(true);
					 
				}while(true);
		
			}else if(choice1==3){
				clearConsole(); 
		        L3:do{
					
					System.out.println("-----------------------------------------------------------------");
					System.out.println("|\t\t\tSEARCH ORDER DETAILS\t\t\t|");
					System.out.println("-----------------------------------------------------------------");
		           
					System.out.print("\nEnter OrderId :");
					String searchOrderId=input.nextLine();
					int index= OrderIdCheck(searchOrderId);
		            
		            
			        if(index==-1){
						input.nextLine();
						L7:do{
							System.out.print("\n\n\nInvalid Order Id..Do you want to Enter again (Y/N) >");
				            char choice3=input.next().charAt(0);
							if(choice3=='Y' || choice3=='y'){
								input.nextLine();
					            clearConsole(); 
					            continue L3;
							}else if(choice3=='N' || choice3=='n'){
								clearConsole();
								break L3;
							}else{
								System.out.println("Invalid input check you have input again :");
					            continue L7;
							}
						}while(true);
					}else{
						String StatusOrder= OrderStatusArray[index]==0 ? "Preparing" :OrderStatusArray[index]==1 ? "Delivered" :"Cancle";
			
			            System.out.println();
						System.out.println("-------------------------------------------------------------------------");
						System.out.printf("%-8s%3s%-8s%3s%-8s%3s%-8s%3s%-11s%3s%-8s%2s\n","Order ID"," ","CustomerId"," ","Name"," ","Quantity"," ","OrderValue"," ","OrderStatus", "|");
						System.out.println("-------------------------------------------------------------------------");
						int Qty=TotalPrice[index]/500;
						System.out.printf("%-8s%3s%-8s%4s%-8s%4s%-8s%1s%5s%-3s%7s%-8s%1s%2s\n",OrderIdArray[index]," ",customerIdArray[index]," ",customerNameArray[index]," ",Qty," ",TotalPrice[index],".00"," ",StatusOrder," ","|");
						System.out.println("-------------------------------------------------------------------------");
								
						System.out.println();
						
		                L5:do{
							System.out.print("Do you want to Search Another order Details(Y/N) ? :");
			               char option4=input.next().charAt(0);
			               if(option4=='Y' || option4=='y'){
							   clearConsole(); 
				               continue L3;
						   }else if(option4=='N' || option4=='n'){
							   clearConsole(); 
				               break L3;
						   }else{
							   System.out.print("Invalid Input... Please Try again :");
			                   continue L5;
						   }
					   }while(true);
				   }
			   }while(true);
		
			}else if(choice1==4){
				clearConsole(); 
				L3:do{
					System.out.println("-----------------------------------------------------------------");
					System.out.println("|\t\t\tSEARCH CUSTOMER DETAILS\t\t\t|");
					System.out.println("-----------------------------------------------------------------");
					input.nextLine();
					
					System.out.print("\nEnter customer Id - ");
					String SearchId=input.nextLine();
					
					for(int i=0;i<customerIdArray.length;i++){
						if(customerIdArray[i].equals(SearchId)){
							System.out.println("\n\nCustomerID - "+customerIdArray[i]);
							System.out.println("Name - "+customerNameArray[i]);
							System.out.println("\nCutomer Order Details");
					        System.out.println("========================");
					        break;	
		                }else{
							System.out.println("\n\n\t\tThis Customer ID is not added yet... ");
				            L5:do{
								System.out.print("\nDo you want to search another customer details ? (Y/N): ");
								char option4=input.next().charAt(0);
			                    if(option4=='Y' || option4=='y'){
									clearConsole(); 
				                    continue L3;
						        }else if(option4=='N' || option4=='n'){
									clearConsole(); 
				                    break L3;
						        }else{
									System.out.print("Invalid Input... Please Try again :");
			                        continue L5;
						         }
							 }while(true);
						 }
					 }
	                 System.out.println("\n\n----------------------------------------------");
			         System.out.println("Order_ID    Order_Quantity   Total_Value");
			         System.out.println("----------------------------------------------");
			         
			       
			         for(int i=0;i<OrderIdArray.length;i++){
						 int Qty=TotalPrice[i]/500;
			             System.out.printf("%-8s%-3s\t%-8s%-3s\t%-8s",OrderIdArray[i],"",Qty,"",TotalPrice[i]);
			             System.out.print("\n----------------------------------------------");
			             input.nextLine();
					 }
					 L6:do{
						 System.out.print("\nDo you want to search another customer details ? (Y/N): ");
						 char option4=input.next().charAt(0);
			             if(option4=='Y' || option4=='y'){
							 clearConsole(); 
				             continue L3;
				         }else if(option4=='N' || option4=='n'){
							 clearConsole(); 
				             break L3;
						 }else{
							 System.out.print("Invalid Input... Please Try again :");
			                 continue L6;
						 }
					 }while(true);
				 }while(true);
				
				
				
			}else if(choice1==5){
				clearConsole(); 
			    L3:do{
					System.out.println("---------------------------------------------------------");
					System.out.println("|\t\t\tVIEW ORDER LIST\t\t\t|");
					System.out.println("---------------------------------------------------------");
					System.out.println();
					System.out.println("[1] Delivered Order");
					System.out.println("[2] Preparing Order");
					System.out.println("[3] Cancle Order");
					System.out.println();
					System.out.print("Enter an option to continue >");
					int statusChoice=input.nextInt();
					
					if(statusChoice==1){
						clearConsole(); 
			            System.out.println("---------------------------------------------------------");
					    System.out.println("|\t\t\tDELIVERED ORDER\t\t\t|");
					    System.out.println("---------------------------------------------------------");
					    
						System.out.println("\n\n-----------------------------------------------------------");
						System.out.printf("%-8s%3s%-8s%3s%-8s%3s%-8s%3s%-11s%2s\n","Order ID"," ","CustomerId"," ","Name"," ","Quantity"," ","OrderValue", "|");
						System.out.println("-----------------------------------------------------------");
						for(int i=0;i<OrderStatusArray.length;i++){
							if(OrderStatusArray[i]==1){
								int Qty=TotalPrice[i]/500;
								System.out.printf("%-8s%3s%-8s%4s%-8s%4s%-8s%1s%5s%-3s%3s%2s\n",OrderIdArray[i]," ",customerIdArray[i]," ",customerNameArray[i]," ",Qty," ",TotalPrice[i],".00"," ","|");
								System.out.println("-----------------------------------------------------------");
							}
						}
		                L5:do{System.out.print("\nDo you want to go to Home Page (Y/N):");
		                char option4=input.next().charAt(0);
						if(option4=='Y' || option4=='y'){
							clearConsole(); 
				            break L3;
						}else if(option4=='N' || option4=='n'){
							clearConsole(); 
				            continue L3;
						}else{
							System.out.print("Invalid Input... Please Try again :");
			                clearConsole(); 
			                continue L5;
						}
					}while(true);
					
				}else if(statusChoice==2){
					clearConsole(); 
					System.out.println("-----------------------------------------------------------------");
					System.out.println("|\t\t\tPREPARING ORDERS\t\t\t|");
					System.out.println("-----------------------------------------------------------------");
					
					System.out.println("\n\n-----------------------------------------------------------");
					System.out.printf("%-8s%3s%-8s%3s%-8s%3s%-8s%3s%-11s%2s\n","Order ID"," ","CustomerId"," ","Name"," ","Quantity"," ","OrderValue", "|");
					System.out.println("-----------------------------------------------------------");
					for(int i=0;i<OrderStatusArray.length;i++){
						if(OrderStatusArray[i]==0){
							int Qty=TotalPrice[i]/500;
							System.out.printf("%-8s%3s%-8s%4s%-8s%4s%-8s%1s%5s%-3s%3s%2s\n",OrderIdArray[i]," ",customerIdArray[i]," ",customerNameArray[i]," ",Qty," ",TotalPrice[i],".00"," ","|");
							System.out.println("-----------------------------------------------------------");
						}
					}
		            L5:do{System.out.print("\nDo you want to go to Home Page (Y/N):");
					char option4=input.next().charAt(0);
					if(option4=='Y' || option4=='y'){
						clearConsole(); 
						break L3;
					}else if(option4=='N' || option4=='n'){
						clearConsole(); 
				        continue L3;
					}else{
						System.out.print("Invalid Input... Please Try again :");
			            clearConsole(); 
			            continue L5;
					}
				}while(true);
			
			}else if(statusChoice==3){
				clearConsole();
				System.out.println("---------------------------------------------------------");
			    System.out.println("|\t\t\tCANCEL ORDERS\t\t\t|");
			    System.out.println("---------------------------------------------------------"); 
			    
				System.out.println("\n\n-----------------------------------------------------------");
				System.out.printf("%-8s%3s%-8s%3s%-8s%3s%-8s%3s%-11s%2s\n","Order ID"," ","CustomerId"," ","Name"," ","Quantity"," ","OrderValue", "|");
				System.out.println("-----------------------------------------------------------");
				for(int i=0;i<OrderStatusArray.length;i++){
					if(OrderStatusArray[i]==2){
						int Qty=TotalPrice[i]/500;
						System.out.printf("%-8s%3s%-8s%4s%-8s%4s%-8s%1s%5s%-3s%3s%2s\n",OrderIdArray[i]," ",customerIdArray[i]," ",customerNameArray[i]," ",Qty," ",TotalPrice[i],".00"," ","|");
						System.out.println("-----------------------------------------------------------");
					}
				}
				L5:do{System.out.print("\nDo you want to go to Home Page (Y/N):");
				char option4=input.next().charAt(0);
				if(option4=='Y' || option4=='y'){
					clearConsole(); 
				    break L3;
				}else if(option4=='N' || option4=='n'){
					clearConsole(); 
				    continue L3;
				}else{
					System.out.print("Invalid Input... Please Try again :");
					clearConsole(); 
					continue L5;
				}
			}while(true);
		}else {
			L5:do{
				System.out.print("You Have entered Invalid Input ..Try Again...(Y/N) ?");
				char option4=input.next().charAt(0);
				if(option4=='Y' || option4=='y'){
					clearConsole(); 
					continue L3;
				}else if(option4=='N' || option4=='n'){
					break L3;
				}else{
					System.out.print("Invalid Input... Please Try again :");
			        continue L5;
				}
			}while(true);
		}
	}while(true);

}else if(choice1==6){
	clearConsole();
	input.nextLine();
	L3:do{
	System.out.println("-----------------------------------------------------------------");
	System.out.println("|\t\t\tUPDATE ORDER DETAILS\t\t\t|");
	System.out.println("-----------------------------------------------------------------");
	System.out.println();
	L8:do{
		System.out.print("Enter Order Id :");
		String UpdateCheckId=input.nextLine();
		int index=OrderIdCheck(UpdateCheckId);
		if(index>=0){
			if(OrderStatusArray[index]==1){
				
				System.out.println("\nThis Order is already delivered...You can not update this Order...");	
				System.out.println();
				L5:do{
					System.out.print("\n\n\nDo you want to update another order details (Y/N) :");	
					char option4=input.next().charAt(0);
					if(option4=='Y' || option4=='y'){
						input.nextLine();
						clearConsole();
						continue L3;
					}else if(option4=='N' || option4=='n'){
						input.nextLine();
					    clearConsole();
						break L3;
					}else{
						System.out.print("Invalid Input... Please Try again :");
						input.nextLine();
						continue L5;
					}
				}while(true);
				
			}else if(OrderStatusArray[index]==2){
				System.out.println("\nThis Order is already canceled...You can not update this Order...");	
				System.out.println();
				L5:do{
					System.out.print("\n\n\nDo you want to update another order details (Y/N) :");	
					char option4=input.next().charAt(0);
					if(option4=='Y' || option4=='y'){
						input.nextLine();
						clearConsole();
						continue L3;
					}else if(option4=='N' || option4=='n'){
						input.nextLine();
					    clearConsole();
					    break L3;
					}else{
						System.out.print("Invalid Input... Please Try again :");
						input.nextLine();
						continue L5;
					}
				}while(true);
			
			}else{
			int Qty=TotalPrice[index]/500;
			System.out.println();
			System.out.println("Order ID    - "+OrderIdArray[index]);
			System.out.println("Customer ID - "+customerIdArray[index]);
			System.out.println("Name        - "+customerNameArray[index]);
			System.out.println("Quantity    - "+Qty);
			System.out.println("OrderValue  - "+TotalPrice[index]);
			System.out.println("OrderStatus - Preparing");
			System.out.println();
			L9:do{
				System.out.println("What do you want to update ?");
			    System.out.println("\t(01) Quantity");
			    System.out.println("\t(02) Status");
			    System.out.println();
				System.out.print("Enter your option :");
				int option=input.nextInt();
			
				if(option==1){
					clearConsole();
					System.out.println("Quantity Update");
					System.out.println("================");
					System.out.println();
					
					System.out.println("Order ID    - "+OrderIdArray[index]);
					System.out.println("Customer ID - "+customerIdArray[index]);
					System.out.println("Name        - "+customerNameArray[index]);
					System.out.println();
					
					System.out.print("Enter Your Quantity update value -");
					int Qtyupdate=input.nextInt();
					System.out.println();
					
					System.out.println("\t update order quantity success fully...");
					TotalPrice[index]=Qtyupdate*500;
					System.out.println();
					
					System.out.println("new order quantity   - "+Qtyupdate);
					System.out.printf("new order value      - "+TotalPrice[index]);
					System.out.println();
					
					L5:do{
						System.out.print("\n\nDo you want to update another order details (Y/N) :");
						char option4=input.next().charAt(0);
						if(option4=='Y' || option4=='y'){
							input.nextLine();
							clearConsole();
							continue L3;
						}else if(option4=='N' || option4=='n'){
							input.nextLine();
							clearConsole();
							break L3;
						}else{
							System.out.print("Invalid Input... Please Try again :");
				            input.nextLine();
							continue L5;
						}
					}while(true);
				
				}else if(option==2){
					L10:do{
						clearConsole();
						System.out.println("Quantity Status");
						System.out.println("================");
						System.out.println();
						System.out.println("Order ID    - "+OrderIdArray[index]);
						System.out.println("Customer ID - "+customerIdArray[index]);
						System.out.println("Name        - "+customerNameArray[index]);
						System.out.println();
						
						System.out.println("\t(0) Cancle");
						System.out.println("\t(1) Preparing");
						System.out.print("\t(2) Delivered");
						L11:do{
							System.out.println();
				            System.out.print("\nEnter new order Status -");
							int newOrderStatus=input.nextInt();
							
							if(newOrderStatus==0){
								System.out.print("\n\tUpdate order Status Succesfully...");
								System.out.println();
								OrderStatusArray[index]=0;
								System.out.println("\nnew Order Status -Canceled");
								System.out.println();
								
								L5:do{
									System.out.print("Do You want to update another Order (Y/N):");
									char option4=input.next().charAt(0);
									if(option4=='Y' || option4=='y'){
										input.nextLine();
										clearConsole();
										continue L3;
									}else if(option4=='N' || option4=='n'){
										input.nextLine();
										clearConsole();
										break L3;
									}else{
										System.out.print("Invalid Input... Please Try again :");
										input.nextLine();
										continue L5;
									}
								}while(true);
							
							}else if(newOrderStatus==1){
								System.out.print("\tUpdate order Status Succesfully...");
								System.out.println();
								OrderStatusArray[index]=1;
	                           
								System.out.println("\nnew Order Status - Preparing");
								System.out.println();
								L5:do{
									System.out.print("Do You want to update another Order (Y/N):");
					                char option4=input.next().charAt(0);
									if(option4=='Y' || option4=='y'){
										input.nextLine();
										clearConsole();
										continue L3;
									}else if(option4=='N' || option4=='n'){
										input.nextLine();
					                    clearConsole();
					                    break L3;
									}else{
										System.out.print("Invalid Input... Please Try again :");
										input.nextLine();
										continue L5;
									}
								}while(true);
							
							}else if(newOrderStatus==2){
								System.out.print("\tUpdate order Status Succesfully...");
								System.out.println();
								OrderStatusArray[index]=2;
								
								System.out.println("\nnew Order Status - Delivered");
								System.out.println();
								L5:do{
									System.out.print("Do You want to update another Order (Y/N):");
									char option4=input.next().charAt(0);
									if(option4=='Y' || option4=='y'){
										input.nextLine();
										clearConsole();
										continue L3;
									}else if(option4=='N' || option4=='n'){
										input.nextLine();
										clearConsole();
										break L3;
									}else{
										System.out.print("Invalid Input... Please Try again :");
										input.nextLine();
										continue L5;
									}
								}while(true);
								
							}else{
								System.out.println();
								System.out.println("Invalid Order Status... Please Try again :");
							}
							System.out.println();
				            L5:do{
								System.out.print("Do you want to update another order details (Y/N) :");
								char option4=input.next().charAt(0);
				
								if(option4=='Y' || option4=='y'){
									input.nextLine();
									clearConsole();
									continue L3;
								}else if(option4=='N' || option4=='n'){
									input.nextLine();
									clearConsole();
									break L3;
								}else{
									System.out.print("Invalid Input... Please Try again :");
									input.nextLine();
									continue L5;
								}
							}while(true);
						}while(true);
					}while(true);
				}
				else{
					System.out.print("Invalid Input... Please Try again :");
				    input.nextLine();
					continue L9;
				}
			}while(true);
		}
	}else{
		System.out.print("Invalid Order number please check...");	
		input.nextLine();
		continue L8;
	}
}while(true);
}while(true);

}else if(choice1==7){
	clearConsole();
	exit();
}
}else{
	System.out.println("You have Entered Invalid input Try Againg ");
}
}while(true);
}
}



		
	


