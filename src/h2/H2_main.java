package h2;

public class H2_main {
		public static void main(String args[]) {
			int i=12;
			int j=8;
			int k=6;
			int min=4;
			int max=5;
			if(i<j) {
				if(i<k) {
					min=i;
					if(k>j) {
						max=k;
					}
					else {
						max=j;
					}
				}
				else {
					min=k;
					if(i>j) {
						max=i;
					}
					else {
						max=j;
					}
				}
			}
			else {
				if(j<k) {
					min=j;
					if(i>k) {
						max=i;
				}
					else {
						max=k;
					}
				}
				else {
					min=k;
					max=i;
					
				}
			}
			System.out.println(min);
			System.out.println(max);
		}

	}
