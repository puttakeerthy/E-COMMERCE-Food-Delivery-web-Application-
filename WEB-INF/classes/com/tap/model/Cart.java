package com.tap.model;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Cart {

	private Map<Integer,CartItem> items;
	
	public Cart() {
		this.items=new HashMap<>();
	}
	
	
	public Map<Integer, CartItem> getItems() {
		return items;
	}


	public void addItemToCard(CartItem cartItem) {
		int itemId=cartItem.getId();
		if(items.containsKey(itemId))
		{
			CartItem exist=items.get(itemId);
			exist.setQuantity(exist.getQuantity()+cartItem.getQuantity());
		}
		else {
			items.put(itemId, cartItem);
		}
	}
	
	
	public void updateItemToCard(int id,int quantity) {
		System.out.println(id +" "+ quantity);
		if(items.containsKey(id))
		{
			if(quantity<=0)
			{
				items.remove(id);
			}
			else {
				items.get(id).
				setQuantity(quantity);
			}
		}
	}
	
	public void deleteItemToCard(int id) {
		if(items.containsKey(id))
		{
			items.remove(id);
		}
	}
	
	public double getTotalPrice() {
		HashSet<CartItem> citem = new HashSet<>(items.values()); // CORRECT

		double total=0.0;
		for(CartItem item:citem)
		{
			total+=item.getTotalPrice();
		}
		return total;
	}
}
