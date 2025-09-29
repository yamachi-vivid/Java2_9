
public class Exp9_PetShop {

	public static void main(String[] args) {
		
		Exp9_CatState status = new Exp9_CatState();
		
		status.name = "ジャスミン";
		status.age = 2;
		status.weight = 3.5;
		status.bloodType = 'A';
		status.syussan = false;
		
		System.out.println("名前：" + status.name);
		System.out.println("年齢：" + status.age);
		System.out.println("体重：" + status.weight);
		System.out.println("血液型：" + status.bloodType);
		
		if(status.syussan) {
		System.out.println("出産経験：あり");
		}else {
			System.out.println("出産経験：なし");
		}
		
		System.out.println();
		
		status.name2 = "ワダ";
		status.age2 = 4;
		status.how = 7;
		status.tennen = true;
		status.yousyoku = false;
		status.syurui = "金魚";
		
		System.out.println("名前：" + status.name2);
		System.out.println("年齢：" + status.age2);
		System.out.println("同時飼育数：" + status.how);
		System.out.println("種類：" + status.syurui);
		
		if(status.tennen) {
		System.out.println("天然である");
		}else {
			System.out.println("天然ではない");
		}
		if(status.yousyoku) {
			System.out.println("養殖である");
			}else {
				System.out.println("養殖ではない");
			}
	}

}
