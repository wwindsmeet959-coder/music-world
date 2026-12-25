.class public final LD0/J;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final d:LD0/J;


# instance fields
.field public final a:LD0/B;

.field public final b:LD0/t;

.field public final c:LD0/w;


# direct methods
.method static constructor <clinit>()V
    .locals 15

    new-instance v14, LD0/J;

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const-wide/16 v1, 0x0

    const-wide/16 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const-wide/16 v8, 0x0

    const v13, 0xffffff

    move-object v0, v14

    invoke-direct/range {v0 .. v13}, LD0/J;-><init>(JJLI0/y;LI0/s;LI0/l;JIJI)V

    sput-object v14, LD0/J;->d:LD0/J;

    return-void
.end method

.method public constructor <init>(JJLI0/y;LI0/s;LI0/l;JIJI)V
    .locals 25

    move/from16 v0, p13

    and-int/lit8 v1, v0, 0x1

    if-eqz v1, :cond_0

    .line 9
    sget-wide v1, Lc0/u;->h:J

    move-wide v4, v1

    goto :goto_0

    :cond_0
    move-wide/from16 v4, p1

    :goto_0
    and-int/lit8 v1, v0, 0x2

    if-eqz v1, :cond_1

    .line 10
    sget-wide v1, LP0/m;->c:J

    move-wide v6, v1

    goto :goto_1

    :cond_1
    move-wide/from16 v6, p3

    :goto_1
    and-int/lit8 v1, v0, 0x4

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    move-object v8, v2

    goto :goto_2

    :cond_2
    move-object/from16 v8, p5

    :goto_2
    and-int/lit8 v1, v0, 0x8

    if-eqz v1, :cond_3

    move-object v9, v2

    goto :goto_3

    :cond_3
    move-object/from16 v9, p6

    :goto_3
    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_4

    move-object v11, v2

    goto :goto_4

    :cond_4
    move-object/from16 v11, p7

    :goto_4
    and-int/lit16 v1, v0, 0x80

    if-eqz v1, :cond_5

    .line 11
    sget-wide v12, LP0/m;->c:J

    move-wide v13, v12

    goto :goto_5

    :cond_5
    move-wide/from16 v13, p8

    .line 12
    :goto_5
    sget-wide v18, Lc0/u;->h:J

    const v1, 0x8000

    and-int/2addr v1, v0

    if-eqz v1, :cond_6

    const/high16 v1, -0x80000000

    goto :goto_6

    :cond_6
    move/from16 v1, p10

    :goto_6
    const/high16 v3, 0x20000

    and-int/2addr v0, v3

    if-eqz v0, :cond_7

    .line 13
    sget-wide v15, LP0/m;->c:J

    move-wide/from16 v23, v15

    goto :goto_7

    :cond_7
    move-wide/from16 v23, p11

    .line 14
    :goto_7
    new-instance v0, LD0/B;

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    move-object v3, v0

    invoke-direct/range {v3 .. v22}, LD0/B;-><init>(JJLI0/y;LI0/s;LI0/t;LI0/l;Ljava/lang/String;JLO0/a;LO0/m;LK0/b;JLO0/h;Lc0/O;Le0/c;)V

    .line 15
    new-instance v3, LD0/t;

    const/high16 v4, -0x80000000

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/high16 v8, -0x80000000

    const/4 v9, 0x0

    move-object/from16 p1, v3

    move/from16 p2, v1

    move/from16 p3, v4

    move-wide/from16 p4, v23

    move-object/from16 p6, v5

    move-object/from16 p7, v2

    move-object/from16 p8, v6

    move/from16 p9, v7

    move/from16 p10, v8

    move-object/from16 p11, v9

    invoke-direct/range {p1 .. p11}, LD0/t;-><init>(IIJLO0/n;LD0/v;LO0/e;IILO0/o;)V

    const/4 v1, 0x0

    move-object/from16 v2, p0

    .line 16
    invoke-direct {v2, v0, v3, v1}, LD0/J;-><init>(LD0/B;LD0/t;LD0/w;)V

    return-void
.end method

.method public constructor <init>(LD0/B;LD0/t;)V
    .locals 2

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object v0, p2, LD0/t;->e:LD0/v;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    .line 7
    :cond_0
    new-instance v1, LD0/w;

    invoke-direct {v1, v0}, LD0/w;-><init>(LD0/v;)V

    move-object v0, v1

    .line 8
    :goto_0
    invoke-direct {p0, p1, p2, v0}, LD0/J;-><init>(LD0/B;LD0/t;LD0/w;)V

    return-void
.end method

.method public constructor <init>(LD0/B;LD0/t;LD0/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LD0/J;->a:LD0/B;

    .line 3
    iput-object p2, p0, LD0/J;->b:LD0/t;

    .line 4
    iput-object p3, p0, LD0/J;->c:LD0/w;

    return-void
.end method

.method public static a(LD0/J;Lc0/C;)LD0/J;
    .locals 32

    move-object/from16 v0, p0

    iget-object v1, v0, LD0/J;->a:LD0/B;

    iget-object v2, v1, LD0/B;->a:LO0/l;

    invoke-interface {v2}, LO0/l;->a()F

    move-result v2

    iget-wide v5, v1, LD0/B;->b:J

    iget-object v7, v1, LD0/B;->c:LI0/y;

    iget-object v8, v1, LD0/B;->d:LI0/s;

    iget-object v9, v1, LD0/B;->e:LI0/t;

    iget-object v10, v1, LD0/B;->f:LI0/l;

    iget-object v11, v1, LD0/B;->g:Ljava/lang/String;

    iget-wide v12, v1, LD0/B;->h:J

    iget-object v14, v1, LD0/B;->i:LO0/a;

    iget-object v15, v1, LD0/B;->j:LO0/m;

    iget-object v4, v1, LD0/B;->k:LK0/b;

    move-object/from16 v16, v14

    move-object/from16 v17, v15

    iget-wide v14, v1, LD0/B;->l:J

    iget-object v3, v1, LD0/B;->m:LO0/h;

    move-wide/from16 v18, v14

    iget-object v15, v1, LD0/B;->n:Lc0/O;

    iget-object v1, v1, LD0/B;->o:Le0/c;

    iget-object v14, v0, LD0/J;->b:LD0/t;

    iget v0, v14, LD0/t;->a:I

    move/from16 v22, v0

    iget v0, v14, LD0/t;->b:I

    move/from16 v23, v0

    move-object/from16 v21, v1

    iget-wide v0, v14, LD0/t;->c:J

    move-wide/from16 v24, v0

    iget-object v0, v14, LD0/t;->d:LO0/n;

    iget-object v1, v14, LD0/t;->f:LO0/e;

    move-object/from16 v27, v1

    iget v1, v14, LD0/t;->g:I

    move/from16 v28, v1

    iget v1, v14, LD0/t;->h:I

    iget-object v14, v14, LD0/t;->i:LO0/o;

    move/from16 v29, v1

    new-instance v1, LD0/J;

    move-object/from16 v31, v1

    new-instance v1, LD0/B;

    move-object/from16 v20, v4

    new-instance v4, LO0/b;

    move-object/from16 v26, v3

    move-object/from16 v3, p1

    invoke-direct {v4, v3, v2}, LO0/b;-><init>(Lc0/N;F)V

    move-object/from16 v2, v26

    move-object v3, v1

    move-object/from16 v30, v14

    move-object/from16 v14, v16

    move-object/from16 v26, v15

    move-object/from16 v15, v17

    move-object/from16 v16, v20

    move-wide/from16 v17, v18

    move-object/from16 v19, v2

    move-object/from16 v20, v26

    invoke-direct/range {v3 .. v21}, LD0/B;-><init>(LO0/l;JLI0/y;LI0/s;LI0/t;LI0/l;Ljava/lang/String;JLO0/a;LO0/m;LK0/b;JLO0/h;Lc0/O;Le0/c;)V

    new-instance v2, LD0/t;

    move-object/from16 v3, p0

    move/from16 v4, v22

    iget-object v3, v3, LD0/J;->c:LD0/w;

    if-eqz v3, :cond_0

    iget-object v5, v3, LD0/w;->a:LD0/v;

    :goto_0
    move-object/from16 v26, v5

    goto :goto_1

    :cond_0
    const/4 v5, 0x0

    goto :goto_0

    :goto_1
    move-object/from16 v20, v2

    move/from16 v21, v4

    move/from16 v22, v23

    move-wide/from16 v23, v24

    move-object/from16 v25, v0

    invoke-direct/range {v20 .. v30}, LD0/t;-><init>(IIJLO0/n;LD0/v;LO0/e;IILO0/o;)V

    move-object/from16 v0, v31

    invoke-direct {v0, v1, v2, v3}, LD0/J;-><init>(LD0/B;LD0/t;LD0/w;)V

    return-object v0
.end method

.method public static b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;
    .locals 29

    move-object/from16 v0, p0

    move/from16 v1, p14

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    iget-object v2, v0, LD0/J;->a:LD0/B;

    iget-object v2, v2, LD0/B;->a:LO0/l;

    invoke-interface {v2}, LO0/l;->b()J

    move-result-wide v2

    goto :goto_0

    :cond_0
    move-wide/from16 v2, p1

    :goto_0
    and-int/lit8 v4, v1, 0x2

    if-eqz v4, :cond_1

    iget-object v4, v0, LD0/J;->a:LD0/B;

    iget-wide v4, v4, LD0/B;->b:J

    move-wide v8, v4

    goto :goto_1

    :cond_1
    move-wide/from16 v8, p3

    :goto_1
    and-int/lit8 v4, v1, 0x4

    if-eqz v4, :cond_2

    iget-object v4, v0, LD0/J;->a:LD0/B;

    iget-object v4, v4, LD0/B;->c:LI0/y;

    move-object v10, v4

    goto :goto_2

    :cond_2
    move-object/from16 v10, p5

    :goto_2
    and-int/lit8 v4, v1, 0x8

    if-eqz v4, :cond_3

    iget-object v4, v0, LD0/J;->a:LD0/B;

    iget-object v4, v4, LD0/B;->d:LI0/s;

    move-object v11, v4

    goto :goto_3

    :cond_3
    move-object/from16 v11, p6

    :goto_3
    iget-object v4, v0, LD0/J;->a:LD0/B;

    iget-object v12, v4, LD0/B;->e:LI0/t;

    and-int/lit8 v5, v1, 0x20

    if-eqz v5, :cond_4

    iget-object v5, v4, LD0/B;->f:LI0/l;

    move-object v13, v5

    goto :goto_4

    :cond_4
    move-object/from16 v13, p7

    :goto_4
    iget-object v14, v4, LD0/B;->g:Ljava/lang/String;

    and-int/lit16 v5, v1, 0x80

    if-eqz v5, :cond_5

    iget-wide v5, v4, LD0/B;->h:J

    move-wide v15, v5

    goto :goto_5

    :cond_5
    move-wide/from16 v15, p8

    :goto_5
    iget-object v5, v4, LD0/B;->i:LO0/a;

    iget-object v7, v4, LD0/B;->j:LO0/m;

    iget-object v6, v4, LD0/B;->k:LK0/b;

    move-object/from16 v17, v14

    move-wide/from16 p1, v15

    iget-wide v14, v4, LD0/B;->l:J

    move-object/from16 v18, v5

    iget-object v5, v4, LD0/B;->m:LO0/h;

    move-object/from16 v22, v5

    iget-object v5, v4, LD0/B;->n:Lc0/O;

    move-object/from16 v23, v5

    iget-object v5, v4, LD0/B;->o:Le0/c;

    move-object/from16 v16, v6

    iget-object v6, v0, LD0/J;->b:LD0/t;

    move-object/from16 v24, v5

    iget v5, v6, LD0/t;->a:I

    move/from16 p4, v5

    iget v5, v6, LD0/t;->b:I

    const/high16 v19, 0x20000

    and-int v19, v1, v19

    if-eqz v19, :cond_6

    move-wide/from16 v19, v14

    iget-wide v14, v6, LD0/t;->c:J

    move-wide/from16 v25, v14

    goto :goto_6

    :cond_6
    move-wide/from16 v19, v14

    move-wide/from16 v25, p10

    :goto_6
    iget-object v15, v6, LD0/t;->d:LO0/n;

    const/high16 v14, 0x80000

    and-int/2addr v14, v1

    if-eqz v14, :cond_7

    iget-object v0, v0, LD0/J;->c:LD0/w;

    goto :goto_7

    :cond_7
    move-object/from16 v0, p12

    :goto_7
    const/high16 v14, 0x100000

    and-int/2addr v1, v14

    if-eqz v1, :cond_8

    iget-object v1, v6, LD0/t;->f:LO0/e;

    goto :goto_8

    :cond_8
    move-object/from16 v1, p13

    :goto_8
    iget v14, v6, LD0/t;->g:I

    move-object/from16 p0, v1

    iget v1, v6, LD0/t;->h:I

    iget-object v6, v6, LD0/t;->i:LO0/o;

    move/from16 p12, v1

    new-instance v1, LD0/J;

    move-object/from16 p14, v1

    new-instance v1, LD0/B;

    move-object/from16 v21, v6

    iget-object v6, v4, LD0/B;->a:LO0/l;

    move-object/from16 p3, v7

    invoke-interface {v6}, LO0/l;->b()J

    move-result-wide v6

    invoke-static {v2, v3, v6, v7}, Lc0/u;->d(JJ)Z

    move-result v6

    if-eqz v6, :cond_9

    iget-object v2, v4, LD0/B;->a:LO0/l;

    move-object v7, v2

    :goto_9
    move-object/from16 v2, v16

    move-object/from16 v3, v21

    goto :goto_b

    :cond_9
    const-wide/16 v6, 0x10

    cmp-long v4, v2, v6

    if-eqz v4, :cond_a

    new-instance v4, LO0/c;

    invoke-direct {v4, v2, v3}, LO0/c;-><init>(J)V

    goto :goto_a

    :cond_a
    sget-object v4, LO0/j;->a:LO0/j;

    :goto_a
    move-object v7, v4

    goto :goto_9

    :goto_b
    move-object v6, v1

    move-object/from16 v4, p3

    move/from16 v27, v14

    move-wide/from16 v20, v19

    move-object/from16 v14, v17

    move-object/from16 v28, v15

    move-wide/from16 v15, p1

    move-object/from16 v17, v18

    move-object/from16 v18, v4

    move-object/from16 v19, v2

    invoke-direct/range {v6 .. v24}, LD0/B;-><init>(LO0/l;JLI0/y;LI0/s;LI0/t;LI0/l;Ljava/lang/String;JLO0/a;LO0/m;LK0/b;JLO0/h;Lc0/O;Le0/c;)V

    new-instance v2, LD0/t;

    if-eqz v0, :cond_b

    iget-object v4, v0, LD0/w;->a:LD0/v;

    goto :goto_c

    :cond_b
    const/4 v4, 0x0

    :goto_c
    move-object/from16 p3, v2

    move/from16 p5, v5

    move-wide/from16 p6, v25

    move-object/from16 p8, v28

    move-object/from16 p9, v4

    move-object/from16 p10, p0

    move/from16 p11, v27

    move-object/from16 p13, v3

    invoke-direct/range {p3 .. p13}, LD0/t;-><init>(IIJLO0/n;LD0/v;LO0/e;IILO0/o;)V

    move-object/from16 v3, p14

    invoke-direct {v3, v1, v2, v0}, LD0/J;-><init>(LD0/B;LD0/t;LD0/w;)V

    return-object v3
.end method

.method public static e(LD0/J;JJLI0/y;LI0/s;LI0/l;JLO0/h;IJI)LD0/J;
    .locals 28

    move-object/from16 v0, p0

    move/from16 v1, p14

    and-int/lit8 v2, v1, 0x2

    if-eqz v2, :cond_0

    sget-wide v2, LP0/m;->c:J

    move-wide v9, v2

    goto :goto_0

    :cond_0
    move-wide/from16 v9, p3

    :goto_0
    and-int/lit8 v2, v1, 0x4

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    move-object v11, v3

    goto :goto_1

    :cond_1
    move-object/from16 v11, p5

    :goto_1
    and-int/lit8 v2, v1, 0x8

    if-eqz v2, :cond_2

    move-object v12, v3

    goto :goto_2

    :cond_2
    move-object/from16 v12, p6

    :goto_2
    and-int/lit8 v2, v1, 0x20

    if-eqz v2, :cond_3

    move-object v14, v3

    goto :goto_3

    :cond_3
    move-object/from16 v14, p7

    :goto_3
    and-int/lit16 v2, v1, 0x80

    if-eqz v2, :cond_4

    sget-wide v4, LP0/m;->c:J

    move-wide/from16 v16, v4

    goto :goto_4

    :cond_4
    move-wide/from16 v16, p8

    :goto_4
    sget-wide v21, Lc0/u;->h:J

    and-int/lit16 v2, v1, 0x1000

    if-eqz v2, :cond_5

    move-object/from16 v23, v3

    goto :goto_5

    :cond_5
    move-object/from16 v23, p10

    :goto_5
    const v2, 0x8000

    and-int/2addr v2, v1

    if-eqz v2, :cond_6

    const/high16 v2, -0x80000000

    goto :goto_6

    :cond_6
    move/from16 v2, p11

    :goto_6
    const/high16 v4, 0x20000

    and-int/2addr v1, v4

    if-eqz v1, :cond_7

    sget-wide v4, LP0/m;->c:J

    move-wide/from16 v26, v4

    goto :goto_7

    :cond_7
    move-wide/from16 v26, p12

    :goto_7
    iget-object v4, v0, LD0/J;->a:LD0/B;

    const/high16 v8, 0x7fc00000    # Float.NaN

    const/4 v7, 0x0

    const/4 v13, 0x0

    const/4 v15, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    move-wide/from16 v5, p1

    invoke-static/range {v4 .. v25}, LD0/D;->a(LD0/B;JLc0/p;FJLI0/y;LI0/s;LI0/t;LI0/l;Ljava/lang/String;JLO0/a;LO0/m;LK0/b;JLO0/h;Lc0/O;Le0/c;)LD0/B;

    move-result-object v1

    iget-object v4, v0, LD0/J;->b:LD0/t;

    const/high16 v5, -0x80000000

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/high16 v9, -0x80000000

    const/4 v10, 0x0

    move-object/from16 p1, v4

    move/from16 p2, v2

    move/from16 p3, v5

    move-wide/from16 p4, v26

    move-object/from16 p6, v6

    move-object/from16 p7, v3

    move-object/from16 p8, v7

    move/from16 p9, v8

    move/from16 p10, v9

    move-object/from16 p11, v10

    invoke-static/range {p1 .. p11}, LD0/u;->a(LD0/t;IIJLO0/n;LD0/v;LO0/e;IILO0/o;)LD0/t;

    move-result-object v2

    iget-object v3, v0, LD0/J;->a:LD0/B;

    if-ne v3, v1, :cond_8

    iget-object v3, v0, LD0/J;->b:LD0/t;

    if-ne v3, v2, :cond_8

    goto :goto_8

    :cond_8
    new-instance v0, LD0/J;

    invoke-direct {v0, v1, v2}, LD0/J;-><init>(LD0/B;LD0/t;)V

    :goto_8
    return-object v0
.end method


# virtual methods
.method public final c()J
    .locals 2

    iget-object v0, p0, LD0/J;->a:LD0/B;

    iget-object v0, v0, LD0/B;->a:LO0/l;

    invoke-interface {v0}, LO0/l;->b()J

    move-result-wide v0

    return-wide v0
.end method

.method public final d(LD0/J;)Z
    .locals 2

    if-eq p0, p1, :cond_1

    iget-object v0, p1, LD0/J;->b:LD0/t;

    iget-object v1, p0, LD0/J;->b:LD0/t;

    invoke-static {v1, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LD0/J;->a:LD0/B;

    iget-object p1, p1, LD0/J;->a:LD0/B;

    invoke-virtual {v0, p1}, LD0/B;->a(LD0/B;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LD0/J;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LD0/J;

    iget-object v1, p1, LD0/J;->a:LD0/B;

    iget-object v3, p0, LD0/J;->a:LD0/B;

    invoke-static {v3, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, LD0/J;->b:LD0/t;

    iget-object v3, p1, LD0/J;->b:LD0/t;

    invoke-static {v1, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, LD0/J;->c:LD0/w;

    iget-object p1, p1, LD0/J;->c:LD0/w;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, LD0/J;->a:LD0/B;

    invoke-virtual {v0}, LD0/B;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, LD0/J;->b:LD0/t;

    invoke-virtual {v1}, LD0/t;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, LD0/J;->c:LD0/w;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LD0/w;->hashCode()I

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "TextStyle(color="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, LD0/J;->c()J

    move-result-wide v1

    invoke-static {v1, v2}, Lc0/u;->j(J)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", brush="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LD0/J;->a:LD0/B;

    iget-object v2, v1, LD0/B;->a:LO0/l;

    invoke-interface {v2}, LO0/l;->c()Lc0/p;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", alpha="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LD0/B;->a:LO0/l;

    invoke-interface {v2}, LO0/l;->a()F

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v2, ", fontSize="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, v1, LD0/B;->b:J

    invoke-static {v2, v3}, LP0/m;->d(J)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", fontWeight="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LD0/B;->c:LI0/y;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", fontStyle="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LD0/B;->d:LI0/s;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", fontSynthesis="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LD0/B;->e:LI0/t;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", fontFamily="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LD0/B;->f:LI0/l;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", fontFeatureSettings="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LD0/B;->g:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ", letterSpacing="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, v1, LD0/B;->h:J

    invoke-static {v2, v3}, LP0/m;->d(J)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", baselineShift="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LD0/B;->i:LO0/a;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", textGeometricTransform="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LD0/B;->j:LO0/m;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", localeList="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LD0/B;->k:LK0/b;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", background="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, v1, LD0/B;->l:J

    const-string v4, ", textDecoration="

    invoke-static {v2, v3, v4, v0}, Lm0/a;->i(JLjava/lang/String;Ljava/lang/StringBuilder;)V

    iget-object v2, v1, LD0/B;->m:LO0/h;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", shadow="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LD0/B;->n:Lc0/O;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", drawStyle="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v1, LD0/B;->o:Le0/c;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", textAlign="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LD0/J;->b:LD0/t;

    iget v2, v1, LD0/t;->a:I

    invoke-static {v2}, LO0/g;->b(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", textDirection="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, v1, LD0/t;->b:I

    invoke-static {v2}, LO0/i;->b(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", lineHeight="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, v1, LD0/t;->c:J

    invoke-static {v2, v3}, LP0/m;->d(J)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", textIndent="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LD0/t;->d:LO0/n;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", platformStyle="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, LD0/J;->c:LD0/w;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", lineHeightStyle="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v1, LD0/t;->f:LO0/e;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", lineBreak="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, v1, LD0/t;->g:I

    invoke-static {v2}, Lp3/l;->a0(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", hyphens="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, v1, LD0/t;->h:I

    invoke-static {v2}, Landroid/support/v4/media/session/b;->a0(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", textMotion="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v1, LD0/t;->i:LO0/o;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
