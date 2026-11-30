package other;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.LinkedList;
import java.util.Queue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class SymmetricTree {

 // Подготовка бинарного (двоичного) дерева.
  public class TreeNode {
      int val;
      TreeNode left;
      TreeNode right;
      TreeNode() {}
      TreeNode(int val) { this.val = val; }
      TreeNode(int val, TreeNode left, TreeNode right) {
          this.val = val;
          this.left = left;
          this.right = right;
      }
  }
    // 1. Создаем нижний уровень (листья)
    TreeNode leftLeft = new TreeNode(3);
    TreeNode leftRight = new TreeNode(4);
    TreeNode rightLeft = new TreeNode(4);
    TreeNode rightRight = new TreeNode(3);

    // 2. Создаем средний уровень и привязываем к нему листья
    TreeNode leftChild = new TreeNode(2, leftLeft, leftRight);
    TreeNode rightChild = new TreeNode(2, rightLeft, rightRight);

    // 3. Создаем корень и привязываем к нему средний уровень
    TreeNode root = new TreeNode(1, leftChild, rightChild);

//---------Решение через рекурсию----------------------------------------
    public boolean isSymmetricRecur(TreeNode root) {
        if (root == null) 
            return true;
        return isSymmetric(root.left, root.right);
    }

    public boolean isSymmetric(TreeNode l, TreeNode r){
        if (l == null || r == null) {
            return l == r;
        }
        return l.val == r.val
            && isSymmetric(l.left, r.right)
            && isSymmetric(l.right, r.left);
    }

//---------Решение через итерацию----------------------------------------
public boolean isSymmetricIter(TreeNode root) {
    if (root == null) {
        return true;
    }

    Queue<TreeNode> queue = new LinkedList<>();
    // Кладем в очередь первую пару узлов для сравнения
    queue.add(root.left);
    queue.add(root.right);

    while (!queue.isEmpty()) {
        // Достаем пару узлов из очереди
        TreeNode l = queue.poll();
        TreeNode r = queue.poll();

        // 1. Если оба пустые — эта пара симметрична, идем к следующей паре
        if (l == null && r == null) {
            continue;
        }

        // 2. Если один пустой, а другой нет, или значения не равны — симметрии нет
        if (l == null || r == null || l.val != r.val) {
            return false;
        }

        // 3. Добавляем в очередь внешнюю пару потомков
        queue.add(l.left);
        queue.add(r.right);

        // 4. Добавляем в очередь внутреннюю пару потомков
        queue.add(l.right);
        queue.add(r.left);
    }

    return true;
}

@Test 
@DisplayName ("Симитричные деревья Symmetric Tree")
public void testIsSymmetricTree(){
    TreeNode treeNode = new TreeNode();
    assertTrue(isSymmetricRecur(treeNode));
    assertTrue(isSymmetricIter(treeNode));
}
}


