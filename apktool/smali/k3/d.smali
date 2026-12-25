.class public final Lk3/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo/s;
.implements Lo/q0;
.implements Lu1/d;
.implements Ly/T;
.implements Lc0/P;


# instance fields
.field public final synthetic d:I

.field public e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(FF)V
    .locals 2

    const/4 v0, 0x3

    iput v0, p0, Lk3/d;->d:I

    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 23
    new-instance v0, Lo/B;

    const v1, 0x3c23d70a    # 0.01f

    .line 24
    invoke-direct {v0, p1, p2, v1}, Lo/B;-><init>(FFF)V

    .line 25
    iput-object v0, p0, Lk3/d;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(FFLo/r;)V
    .locals 1

    const/4 v0, 0x5

    iput v0, p0, Lk3/d;->d:I

    if-eqz p3, :cond_0

    .line 18
    new-instance v0, LE2/z;

    invoke-direct {v0, p1, p2, p3}, LE2/z;-><init>(FFLo/r;)V

    goto :goto_0

    .line 19
    :cond_0
    new-instance v0, Lk3/d;

    invoke-direct {v0, p1, p2}, Lk3/d;-><init>(FF)V

    .line 20
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 21
    new-instance p1, Lh1/m;

    invoke-direct {p1, v0}, Lh1/m;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Lk3/d;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    iput p1, p0, Lk3/d;->d:I

    packed-switch p1, :pswitch_data_0

    .line 2
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, Lk3/d;->e:Ljava/lang/Object;

    return-void

    .line 4
    :pswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void

    .line 5
    :pswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance p1, Ll/n;

    const/16 v0, 0xa

    .line 7
    invoke-direct {p1, v0}, Ll/n;-><init>(I)V

    .line 8
    iput-object p1, p0, Lk3/d;->e:Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x6
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lk3/d;->d:I

    iput-object p2, p0, Lk3/d;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LP0/b;)V
    .locals 2

    const/4 v0, 0x2

    iput v0, p0, Lk3/d;->d:I

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    new-instance v0, Ln/z;

    .line 11
    sget v1, Ln/D;->a:F

    .line 12
    invoke-direct {v0, v1, p1}, Ln/z;-><init>(FLP0/b;)V

    iput-object v0, p0, Lk3/d;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Li3/a;)V
    .locals 9

    const/4 v0, 0x0

    iput v0, p0, Lk3/d;->d:I

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    new-instance v0, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 15
    sget-object v6, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 16
    new-instance v7, Ljava/util/concurrent/SynchronousQueue;

    invoke-direct {v7}, Ljava/util/concurrent/SynchronousQueue;-><init>()V

    const v3, 0x7fffffff

    const-wide/16 v4, 0x3c

    const/4 v2, 0x0

    move-object v1, v0

    move-object v8, p1

    .line 17
    invoke-direct/range {v1 .. v8}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    iput-object v0, p0, Lk3/d;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    iget-object v0, p0, Lk3/d;->e:Ljava/lang/Object;

    check-cast v0, Lh1/m;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    return v0
.end method

.method public b(ILjava/io/Serializable;)V
    .locals 3

    packed-switch p1, :pswitch_data_0

    :pswitch_0
    const-string v0, ""

    goto :goto_0

    :pswitch_1
    const-string v0, "RESULT_DELETE_SKIP_FILE_SUCCESS"

    goto :goto_0

    :pswitch_2
    const-string v0, "RESULT_INSTALL_SKIP_FILE_SUCCESS"

    goto :goto_0

    :pswitch_3
    const-string v0, "RESULT_PARSE_EXCEPTION"

    goto :goto_0

    :pswitch_4
    const-string v0, "RESULT_IO_EXCEPTION"

    goto :goto_0

    :pswitch_5
    const-string v0, "RESULT_BASELINE_PROFILE_NOT_FOUND"

    goto :goto_0

    :pswitch_6
    const-string v0, "RESULT_DESIRED_FORMAT_UNSUPPORTED"

    goto :goto_0

    :pswitch_7
    const-string v0, "RESULT_NOT_WRITABLE"

    goto :goto_0

    :pswitch_8
    const-string v0, "RESULT_UNSUPPORTED_ART_VERSION"

    goto :goto_0

    :pswitch_9
    const-string v0, "RESULT_ALREADY_INSTALLED"

    goto :goto_0

    :pswitch_a
    const-string v0, "RESULT_INSTALL_SUCCESS"

    :goto_0
    const/4 v1, 0x6

    const-string v2, "ProfileInstaller"

    if-eq p1, v1, :cond_0

    const/4 v1, 0x7

    if-eq p1, v1, :cond_0

    const/16 v1, 0x8

    if-eq p1, v1, :cond_0

    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    :cond_0
    check-cast p2, Ljava/lang/Throwable;

    invoke-static {v2, v0, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_1
    iget-object p2, p0, Lk3/d;->e:Ljava/lang/Object;

    check-cast p2, Landroidx/profileinstaller/ProfileInstallReceiver;

    invoke-virtual {p2, p1}, Landroid/content/BroadcastReceiver;->setResultCode(I)V

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public c(JLP0/k;LP0/b;)Lc0/H;
    .locals 0

    new-instance p1, Lc0/E;

    iget-object p2, p0, Lk3/d;->e:Ljava/lang/Object;

    check-cast p2, Lc0/i;

    invoke-direct {p1, p2}, Lc0/E;-><init>(Lc0/i;)V

    return-object p1
.end method

.method public d()V
    .locals 2

    const-string v0, "ProfileInstaller"

    const-string v1, "DIAGNOSTIC_PROFILE_IS_COMPRESSED"

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public e(JLo/r;Lo/r;Lo/r;)Lo/r;
    .locals 7

    iget-object v0, p0, Lk3/d;->e:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lh1/m;

    move-wide v2, p1

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-virtual/range {v1 .. v6}, Lh1/m;->e(JLo/r;Lo/r;Lo/r;)Lo/r;

    move-result-object p1

    return-object p1
.end method

.method public f(JLo/r;Lo/r;Lo/r;)Lo/r;
    .locals 7

    iget-object v0, p0, Lk3/d;->e:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lh1/m;

    move-wide v2, p1

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-virtual/range {v1 .. v6}, Lh1/m;->f(JLo/r;Lo/r;Lo/r;)Lo/r;

    move-result-object p1

    return-object p1
.end method

.method public g(Lo/r;Lo/r;Lo/r;)J
    .locals 1

    iget-object v0, p0, Lk3/d;->e:Ljava/lang/Object;

    check-cast v0, Lh1/m;

    invoke-virtual {v0, p1, p2, p3}, Lh1/m;->g(Lo/r;Lo/r;Lo/r;)J

    move-result-wide p1

    return-wide p1
.end method

.method public get(I)Lo/A;
    .locals 0

    iget p1, p0, Lk3/d;->d:I

    packed-switch p1, :pswitch_data_0

    iget-object p1, p0, Lk3/d;->e:Ljava/lang/Object;

    check-cast p1, Lo/A;

    return-object p1

    :pswitch_0
    iget-object p1, p0, Lk3/d;->e:Ljava/lang/Object;

    check-cast p1, Lo/B;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public h(Lo/r;Lo/r;Lo/r;)Lo/r;
    .locals 1

    iget-object v0, p0, Lk3/d;->e:Ljava/lang/Object;

    check-cast v0, Lh1/m;

    invoke-virtual {v0, p1, p2, p3}, Lh1/m;->h(Lo/r;Lo/r;Lo/r;)Lo/r;

    move-result-object p1

    return-object p1
.end method

.method public i(Landroid/view/KeyEvent;)I
    .locals 6

    invoke-virtual {p1}, Landroid/view/KeyEvent;->isShiftPressed()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Landroid/view/KeyEvent;->isCtrlPressed()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    invoke-static {v0}, Ld1/d;->a(I)J

    move-result-wide v2

    sget-wide v4, Ly/j0;->i:J

    invoke-static {v2, v3, v4, v5}, Lm0/b;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v1, 0x23

    goto/16 :goto_0

    :cond_0
    sget-wide v4, Ly/j0;->j:J

    invoke-static {v2, v3, v4, v5}, Lm0/b;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v1, 0x24

    goto/16 :goto_0

    :cond_1
    sget-wide v4, Ly/j0;->k:J

    invoke-static {v2, v3, v4, v5}, Lm0/b;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_2

    const/16 v1, 0x26

    goto/16 :goto_0

    :cond_2
    sget-wide v4, Ly/j0;->l:J

    invoke-static {v2, v3, v4, v5}, Lm0/b;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_f

    const/16 v1, 0x25

    goto/16 :goto_0

    :cond_3
    invoke-virtual {p1}, Landroid/view/KeyEvent;->isCtrlPressed()Z

    move-result v0

    if-eqz v0, :cond_b

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    invoke-static {v0}, Ld1/d;->a(I)J

    move-result-wide v2

    sget-wide v4, Ly/j0;->i:J

    invoke-static {v2, v3, v4, v5}, Lm0/b;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_4

    const/4 v1, 0x4

    goto/16 :goto_0

    :cond_4
    sget-wide v4, Ly/j0;->j:J

    invoke-static {v2, v3, v4, v5}, Lm0/b;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_5

    const/4 v1, 0x3

    goto/16 :goto_0

    :cond_5
    sget-wide v4, Ly/j0;->k:J

    invoke-static {v2, v3, v4, v5}, Lm0/b;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_6

    const/4 v1, 0x6

    goto/16 :goto_0

    :cond_6
    sget-wide v4, Ly/j0;->l:J

    invoke-static {v2, v3, v4, v5}, Lm0/b;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_7

    const/4 v1, 0x5

    goto/16 :goto_0

    :cond_7
    sget-wide v4, Ly/j0;->c:J

    invoke-static {v2, v3, v4, v5}, Lm0/b;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_8

    const/16 v1, 0x14

    goto/16 :goto_0

    :cond_8
    sget-wide v4, Ly/j0;->t:J

    invoke-static {v2, v3, v4, v5}, Lm0/b;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_9

    const/16 v1, 0x17

    goto :goto_0

    :cond_9
    sget-wide v4, Ly/j0;->s:J

    invoke-static {v2, v3, v4, v5}, Lm0/b;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_a

    const/16 v1, 0x16

    goto :goto_0

    :cond_a
    sget-wide v4, Ly/j0;->h:J

    invoke-static {v2, v3, v4, v5}, Lm0/b;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_f

    const/16 v1, 0x2b

    goto :goto_0

    :cond_b
    invoke-virtual {p1}, Landroid/view/KeyEvent;->isShiftPressed()Z

    move-result v0

    if-eqz v0, :cond_d

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    invoke-static {v0}, Ld1/d;->a(I)J

    move-result-wide v2

    sget-wide v4, Ly/j0;->o:J

    invoke-static {v2, v3, v4, v5}, Lm0/b;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_c

    const/16 v1, 0x29

    goto :goto_0

    :cond_c
    sget-wide v4, Ly/j0;->p:J

    invoke-static {v2, v3, v4, v5}, Lm0/b;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_f

    const/16 v1, 0x2a

    goto :goto_0

    :cond_d
    invoke-virtual {p1}, Landroid/view/KeyEvent;->isAltPressed()Z

    move-result v0

    if-eqz v0, :cond_f

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    invoke-static {v0}, Ld1/d;->a(I)J

    move-result-wide v2

    sget-wide v4, Ly/j0;->s:J

    invoke-static {v2, v3, v4, v5}, Lm0/b;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_e

    const/16 v1, 0x18

    goto :goto_0

    :cond_e
    sget-wide v4, Ly/j0;->t:J

    invoke-static {v2, v3, v4, v5}, Lm0/b;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_f

    const/16 v1, 0x19

    :cond_f
    :goto_0
    if-nez v1, :cond_10

    iget-object v0, p0, Lk3/d;->e:Ljava/lang/Object;

    check-cast v0, Ly/U;

    invoke-virtual {v0, p1}, Ly/U;->i(Landroid/view/KeyEvent;)I

    move-result v1

    :cond_10
    return v1
.end method

.method public j(B)V
    .locals 1

    iget-object v0, p0, Lk3/d;->e:Ljava/lang/Object;

    check-cast v0, Landroid/os/Parcel;

    invoke-virtual {v0, p1}, Landroid/os/Parcel;->writeByte(B)V

    return-void
.end method

.method public k(F)V
    .locals 1

    iget-object v0, p0, Lk3/d;->e:Ljava/lang/Object;

    check-cast v0, Landroid/os/Parcel;

    invoke-virtual {v0, p1}, Landroid/os/Parcel;->writeFloat(F)V

    return-void
.end method

.method public l(J)V
    .locals 8

    invoke-static {p1, p2}, LP0/m;->b(J)J

    move-result-wide v0

    const-wide/16 v2, 0x0

    invoke-static {v0, v1, v2, v3}, LP0/n;->a(JJ)Z

    move-result v4

    const/4 v5, 0x0

    if-eqz v4, :cond_0

    goto :goto_0

    :cond_0
    const-wide v6, 0x100000000L

    invoke-static {v0, v1, v6, v7}, LP0/n;->a(JJ)Z

    move-result v4

    if-eqz v4, :cond_1

    const/4 v5, 0x1

    goto :goto_0

    :cond_1
    const-wide v6, 0x200000000L

    invoke-static {v0, v1, v6, v7}, LP0/n;->a(JJ)Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v5, 0x2

    :cond_2
    :goto_0
    invoke-virtual {p0, v5}, Lk3/d;->j(B)V

    invoke-static {p1, p2}, LP0/m;->b(J)J

    move-result-wide v0

    invoke-static {v0, v1, v2, v3}, LP0/n;->a(JJ)Z

    move-result v0

    if-nez v0, :cond_3

    invoke-static {p1, p2}, LP0/m;->c(J)F

    move-result p1

    invoke-virtual {p0, p1}, Lk3/d;->k(F)V

    :cond_3
    return-void
.end method

.method public m(LA/A;Lv0/t;)LA/A;
    .locals 35

    move-object/from16 v0, p1

    new-instance v1, Ll/n;

    iget-object v2, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    invoke-direct {v1, v3}, Ll/n;-><init>(I)V

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v3, :cond_4

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lo0/u;

    iget-wide v7, v6, Lo0/u;->a:J

    move-object/from16 v9, p0

    iget-object v10, v9, Lk3/d;->e:Ljava/lang/Object;

    check-cast v10, Ll/n;

    iget-object v11, v10, Ll/n;->e:[J

    iget v12, v10, Ll/n;->g:I

    invoke-static {v11, v12, v7, v8}, Lm/a;->b([JIJ)I

    move-result v7

    if-ltz v7, :cond_0

    iget-object v8, v10, Ll/n;->f:[Ljava/lang/Object;

    aget-object v7, v8, v7

    sget-object v8, Ll/o;->a:Ljava/lang/Object;

    if-ne v7, v8, :cond_1

    :cond_0
    const/4 v7, 0x0

    :cond_1
    check-cast v7, Lo0/t;

    if-nez v7, :cond_2

    iget-wide v7, v6, Lo0/u;->b:J

    iget-wide v11, v6, Lo0/u;->d:J

    move-wide/from16 v24, v7

    move-wide/from16 v26, v11

    const/16 v28, 0x0

    move-object/from16 v8, p2

    goto :goto_1

    :cond_2
    iget-wide v11, v7, Lo0/t;->b:J

    move-object/from16 v8, p2

    invoke-virtual {v8, v11, v12}, Lv0/t;->F(J)J

    move-result-wide v11

    iget-wide v13, v7, Lo0/t;->a:J

    iget-boolean v7, v7, Lo0/t;->c:Z

    move/from16 v28, v7

    move-wide/from16 v26, v11

    move-wide/from16 v24, v13

    :goto_1
    new-instance v7, Lo0/s;

    iget-object v11, v6, Lo0/u;->i:Ljava/util/ArrayList;

    move-object/from16 v30, v11

    iget-wide v11, v6, Lo0/u;->j:J

    move-wide/from16 v31, v11

    iget-wide v11, v6, Lo0/u;->k:J

    move-wide/from16 v33, v11

    iget-wide v11, v6, Lo0/u;->a:J

    move-wide/from16 v16, v11

    iget-wide v13, v6, Lo0/u;->b:J

    move-wide/from16 v18, v13

    iget-wide v13, v6, Lo0/u;->d:J

    move-wide/from16 v20, v13

    iget-boolean v13, v6, Lo0/u;->e:Z

    move/from16 v22, v13

    iget v13, v6, Lo0/u;->f:F

    move/from16 v23, v13

    iget v13, v6, Lo0/u;->g:I

    move/from16 v29, v13

    move-object v15, v7

    invoke-direct/range {v15 .. v34}, Lo0/s;-><init>(JJJZFJJZILjava/util/ArrayList;JJ)V

    invoke-virtual {v1, v11, v12, v7}, Ll/n;->b(JLjava/lang/Object;)V

    iget-wide v11, v6, Lo0/u;->a:J

    iget-boolean v7, v6, Lo0/u;->e:Z

    if-eqz v7, :cond_3

    new-instance v14, Lo0/t;

    move/from16 v20, v5

    iget-wide v4, v6, Lo0/u;->b:J

    move-object/from16 v21, v2

    move/from16 v22, v3

    iget-wide v2, v6, Lo0/u;->c:J

    move-object v13, v14

    move-object v6, v14

    move-wide v14, v4

    move-wide/from16 v16, v2

    move/from16 v18, v7

    invoke-direct/range {v13 .. v18}, Lo0/t;-><init>(JJZ)V

    invoke-virtual {v10, v11, v12, v6}, Ll/n;->b(JLjava/lang/Object;)V

    goto :goto_2

    :cond_3
    move-object/from16 v21, v2

    move/from16 v22, v3

    move/from16 v20, v5

    invoke-virtual {v10, v11, v12}, Ll/n;->c(J)V

    :goto_2
    add-int/lit8 v5, v20, 0x1

    move-object/from16 v2, v21

    move/from16 v3, v22

    goto/16 :goto_0

    :cond_4
    move-object/from16 v9, p0

    new-instance v2, LA/A;

    const/16 v3, 0x12

    invoke-direct {v2, v1, v0, v3}, LA/A;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    return-object v2
.end method
