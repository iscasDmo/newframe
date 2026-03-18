package cn.ac.iscas.common.jgit.tools;

import cn.ac.iscas.common.jgit.tools.exception.JGitException;
import cn.ac.iscas.common.jgit.tools.model.CompareResult;
import org.eclipse.jgit.api.Status;
import org.eclipse.jgit.lib.Ref;
import org.eclipse.jgit.revwalk.RevCommit;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/**
 *
 * @author zhuquanwen

 * @date 2021/11/24 10:31
 
 */
class JGitUtilsTest {

    @Test
    void initTest() throws JGitException {
        JGitUtils.gitInit("c:/tmp/jgit");
        Assertions.assertTrue(true);
    }

    @Test
    void cloneTest() throws JGitException {
        String localRepoPath = "c:/tmp/jgit2";
        JGitUtils.gitClone("http://172.16.10.190:8090/zhuquanwen/data-collect.git",
                localRepoPath, "master", "zhuquanwen", "zhuquanwen");
        Assertions.assertTrue(new File(localRepoPath).exists());
    }

    @Test
    void addTest() throws JGitException {
        JGitUtils.gitAdd("aaa.txt", "c:/tmp/jgit");
        Assertions.assertTrue(true);
    }

    @Test
    void commitTest() throws JGitException {
        JGitUtils.gitCommit("commit3!!", "D:/tmp/jgit");
        Assertions.assertTrue(true);
    }

    @Test
    void pullTest() throws JGitException {
        JGitUtils.gitPull("master", "D:/tmp/jgit");
        Assertions.assertTrue(true);
    }

    @Test
    void pushTest() throws JGitException {
        JGitUtils.gitPush("http://172.16.10.190:8090/zhuquanwen/data-collect.git", "D:/tmp/jgit",
                "master", "zhuquanwen", "zhuquanwen");
        Assertions.assertTrue(true);
    }

    @Test
    void branchATest() throws JGitException {
        List<Ref> refs = JGitUtils.gitBranchA("d:/tmp/jgit");
        for (Ref ref : refs) {
            System.out.println("ref:" + ref);
            System.out.println("name:" + ref.getName());
            System.out.println("leafName:" + ref.getLeaf().getName());
            System.out.println("targetName:" + ref.getTarget().getName());
            System.out.println("objectId:" + ref.getObjectId());
        }
        Assertions.assertTrue(true);
    }

    @Test
    void branchRTest() throws JGitException {
        List<Ref> refs = JGitUtils.gitBranchR("d:/tmp/jgit");
        for (Ref ref : refs) {
            System.out.println("ref:" + ref);
            System.out.println("name:" + ref.getName());
            System.out.println("leafName:" + ref.getLeaf().getName());
            System.out.println("targetName:" + ref.getTarget().getName());
            System.out.println("objectId:" + ref.getObjectId());
        }
        Assertions.assertTrue(true);
    }

    @Test
    void branchTest() throws JGitException {
        List<Ref> refs = JGitUtils.gitBranch("d:/tmp/jgit");
        for (Ref ref : refs) {
            System.out.println("ref:" + ref);
            System.out.println("name:" + ref.getName());
            System.out.println("leafName:" + ref.getLeaf().getName());
            System.out.println("targetName:" + ref.getTarget().getName());
            System.out.println("objectId:" + ref.getObjectId());
        }
        Assertions.assertTrue(true);
    }

    @Test
    void checkoutTest() throws JGitException {
        Ref ref = JGitUtils.gitCheckout("d:/tmp/jgit", "test");
        System.out.println("ref:" + ref);
        System.out.println("name:" + ref.getName());
        System.out.println("leafName:" + ref.getLeaf().getName());
        System.out.println("targetName:" + ref.getTarget().getName());
        System.out.println("objectId:" + ref.getObjectId());
        Assertions.assertTrue(true);
    }

    @Test
    void checkoutBTest() throws JGitException {
        Ref ref = JGitUtils.gitCheckoutB("d:/tmp/jgit", "test");
        System.out.println("ref:" + ref);
        System.out.println("name:" + ref.getName());
        System.out.println("leafName:" + ref.getLeaf().getName());
        System.out.println("targetName:" + ref.getTarget().getName());
        System.out.println("objectId:" + ref.getObjectId());
        Assertions.assertTrue(true);
    }

    @Test
    void statusTest() throws JGitException {
        Status status = JGitUtils.gitStatus("d:/tmp/jgit");
        System.out.println(status);
        Assertions.assertTrue(true);
    }

    @Test
    void logTest() throws JGitException {
        Iterable<RevCommit> revCommits = JGitUtils.gitLog("D:/tmp/jgit");
        Iterator<RevCommit> iterator = revCommits.iterator();
        while (iterator.hasNext()) {
            RevCommit next = iterator.next();
            System.out.println("commitinfo:" + next);
            System.out.println("commit id:" + next.getId());
            System.out.println("commit name:" + next.getName());
            System.out.println("commit time:" + next.getCommitTime());
            System.out.println("commit fullMessage:" + next.getFullMessage());
            System.out.println("commit shortMessage:" + next.getShortMessage());
        }
        Assertions.assertTrue(true);
    }

    @Test
    void diff() throws JGitException {
        List<String> diffs = JGitUtils.diff("eb53e57f8fdab0fc9ee3115b604f702e6a3f0bf0", "50fcc23cbb8b6234c74cac836022c0e20895a6eb",
                "C:/ideaProjects/newframe/common/common-jgit-tools/tmp/111");
        System.out.println(diffs);
        Assertions.assertFalse(diffs.isEmpty());
    }

    @Test
    void compare() throws JGitException, IOException {
        List<CompareResult> compare = JGitUtils.compare("1.翁违规违规1111\n" +
                        "2.违规为各位\n" +
                        "\n" +
                        "3.违wgwe位\n" +
                        "\n" +
                        "4.违规为各位\n" +
                        "5.wegweg\n" +
                        "6.wehwweh",
                "1.翁违规违规\n" +
                        "2.违规为各位\n" +
                        "3.违规为各位\n" +
                        "4.违规为各位");
        System.out.println(compare);
        Assertions.assertFalse(compare.isEmpty());
    }

}