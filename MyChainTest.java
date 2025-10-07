import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MyChainTest {

    @Test
    public void testAddAndToArray() {
        MyChain list = new MyChain();
        list.add("A");
        list.add("B");
        list.add("C");

        Object[] arr = list.toArray();
        assertArrayEquals(new Object[]{"A", "B", "C"}, arr,
                "Жагсаалтын элементүүд нэмсэн дарааллаар хэвээрээ байх ёстой");
    }

    @Test
    public void testAddRange() {
        MyChain list = new MyChain();
        Object[] items = {"X", "Y", "Z"};
        list.addRange(items);

        Object[] arr = list.toArray();
        assertArrayEquals(new Object[]{"X", "Y", "Z"}, arr,
                "addRange() функц нь массивын бүх элементүүдийг жагсаалтад нэмсэн байх ёстой");
    }

    @Test
    public void testUnion() {
        MyChain list1 = new MyChain();
        list1.addRange(new Object[]{"A", "B", "C"});
        MyChain list2 = new MyChain();
        list2.addRange(new Object[]{"C", "D"});

        MyChain unionList = list1.union(list2);
        Object[] result = unionList.toArray();

        assertTrue(containsAll(result, new Object[]{"A", "B", "C", "D"}),
                "union() нь хоёр жагсаалтын бүх давхардаагүй элементүүдийг агуулсан байх ёстой");
        assertEquals(4, result.length, "union жагсаалт 4 элементийг агуулсан байх ёстой");
    }

    @Test
    public void testIntersection() {
        MyChain list1 = new MyChain();
        list1.addRange(new Object[]{"A", "B", "C"});
        MyChain list2 = new MyChain();
        list2.addRange(new Object[]{"B", "C", "D"});

        MyChain inter = list1.intersection(list2);
        Object[] result = inter.toArray();
        assertTrue(containsAll(result, new Object[]{"B", "C"}),
                "intersection() нь зөвхөн хоёуланд нь байгаа элементүүдийг агуулсан байх ёстой");
        assertEquals(2, result.length, "intersection жагсаалт 2 элементийг агуулсан байх ёстой");
    }

    @Test
    public void testEmptyUnionAndIntersection() {
        MyChain list1 = new MyChain();
        MyChain list2 = new MyChain();

        assertEquals(0, list1.union(list2).toArray().length,
                "Хоёр хоосон жагсаалтын нийлбэр хоосон байх ёстой");
        assertEquals(0, list1.intersection(list2).toArray().length,
                "Хоёр хоосон жагсаалтын огтлолцол хоосон байх ёстой");
    }

    private boolean containsAll(Object[] actual, Object[] expected) {
        for (Object e : expected) {
            boolean found = false;
            for (Object a : actual) {
                if (a.equals(e)) {
                    found = true;
                    break;
                }
            }
            if (!found) return false;
        }
        return true;
    }
}
