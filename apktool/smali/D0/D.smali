.class public abstract LD0/D;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:J

.field public static final b:J

.field public static final c:J

.field public static final d:LO0/l;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const/16 v0, 0xe

    invoke-static {v0}, Lp3/l;->M(I)J

    move-result-wide v0

    sput-wide v0, LD0/D;->a:J

    const/4 v0, 0x0

    invoke-static {v0}, Lp3/l;->M(I)J

    move-result-wide v0

    sput-wide v0, LD0/D;->b:J

    sget-wide v0, Lc0/u;->g:J

    sput-wide v0, LD0/D;->c:J

    sget-wide v0, Lc0/u;->b:J

    const-wide/16 v2, 0x10

    cmp-long v2, v0, v2

    if-eqz v2, :cond_0

    new-instance v2, LO0/c;

    invoke-direct {v2, v0, v1}, LO0/c;-><init>(J)V

    goto :goto_0

    :cond_0
    sget-object v2, LO0/j;->a:LO0/j;

    :goto_0
    sput-object v2, LD0/D;->d:LO0/l;

    return-void
.end method

.method public static final a(LD0/B;JLc0/p;FJLI0/y;LI0/s;LI0/t;LI0/l;Ljava/lang/String;JLO0/a;LO0/m;LK0/b;JLO0/h;Lc0/O;Le0/c;)LD0/B;
    .locals 19

    move-object/from16 v0, p0

    move-wide/from16 v1, p1

    move-object/from16 v3, p3

    move/from16 v4, p4

    move-object/from16 v5, p7

    move-object/from16 v6, p8

    move-object/from16 v7, p9

    move-object/from16 v8, p10

    move-object/from16 v9, p11

    move-object/from16 v10, p14

    move-object/from16 v11, p15

    move-object/from16 v12, p16

    move-wide/from16 v13, p17

    move-object/from16 v15, p19

    invoke-static/range {p5 .. p6}, Lp3/l;->U(J)Z

    move-result v16

    const-wide/16 v17, 0x10

    if-nez v16, :cond_3

    iget-wide v13, v0, LD0/B;->b:J

    move-wide/from16 v11, p5

    invoke-static {v11, v12, v13, v14}, LP0/m;->a(JJ)Z

    move-result v13

    if-eqz v13, :cond_0

    goto :goto_0

    :cond_0
    move-object/from16 v13, p15

    :cond_1
    move-wide/from16 v11, p17

    :cond_2
    move-object/from16 v15, p21

    goto/16 :goto_2

    :cond_3
    move-wide/from16 v11, p5

    :goto_0
    if-nez v3, :cond_4

    cmp-long v13, v1, v17

    if-eqz v13, :cond_4

    iget-object v13, v0, LD0/B;->a:LO0/l;

    invoke-interface {v13}, LO0/l;->b()J

    move-result-wide v13

    invoke-static {v1, v2, v13, v14}, Lc0/u;->d(JJ)Z

    move-result v13

    if-eqz v13, :cond_0

    :cond_4
    if-eqz v6, :cond_5

    iget-object v13, v0, LD0/B;->d:LI0/s;

    invoke-virtual {v6, v13}, LI0/s;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_0

    :cond_5
    if-eqz v5, :cond_6

    iget-object v13, v0, LD0/B;->c:LI0/y;

    invoke-virtual {v5, v13}, LI0/y;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_0

    :cond_6
    if-eqz v8, :cond_7

    iget-object v13, v0, LD0/B;->f:LI0/l;

    if-ne v8, v13, :cond_0

    :cond_7
    invoke-static/range {p12 .. p13}, Lp3/l;->U(J)Z

    move-result v13

    if-nez v13, :cond_8

    iget-wide v13, v0, LD0/B;->h:J

    move-wide/from16 v11, p12

    invoke-static {v11, v12, v13, v14}, LP0/m;->a(JJ)Z

    move-result v13

    if-eqz v13, :cond_0

    goto :goto_1

    :cond_8
    move-wide/from16 v11, p12

    :goto_1
    if-eqz v15, :cond_9

    iget-object v13, v0, LD0/B;->m:LO0/h;

    invoke-virtual {v15, v13}, LO0/h;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_0

    :cond_9
    iget-object v13, v0, LD0/B;->a:LO0/l;

    invoke-interface {v13}, LO0/l;->c()Lc0/p;

    move-result-object v13

    invoke-static {v3, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_0

    if-eqz v3, :cond_a

    iget-object v13, v0, LD0/B;->a:LO0/l;

    invoke-interface {v13}, LO0/l;->a()F

    move-result v13

    cmpg-float v13, v4, v13

    if-nez v13, :cond_0

    :cond_a
    if-eqz v7, :cond_b

    iget-object v13, v0, LD0/B;->e:LI0/t;

    invoke-virtual {v7, v13}, LI0/t;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_0

    :cond_b
    if-eqz v9, :cond_c

    iget-object v13, v0, LD0/B;->g:Ljava/lang/String;

    invoke-virtual {v9, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_0

    :cond_c
    if-eqz v10, :cond_d

    iget-object v13, v0, LD0/B;->i:LO0/a;

    invoke-virtual {v10, v13}, LO0/a;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_0

    :cond_d
    move-object/from16 v13, p15

    if-eqz v13, :cond_e

    iget-object v14, v0, LD0/B;->j:LO0/m;

    invoke-virtual {v13, v14}, LO0/m;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_1

    :cond_e
    move-object/from16 v14, p16

    if-eqz v14, :cond_f

    iget-object v11, v0, LD0/B;->k:LK0/b;

    invoke-virtual {v14, v11}, LK0/b;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_1

    :cond_f
    move-wide/from16 v11, p17

    cmp-long v16, v11, v17

    if-eqz v16, :cond_10

    iget-wide v14, v0, LD0/B;->l:J

    invoke-static {v11, v12, v14, v15}, Lc0/u;->d(JJ)Z

    move-result v14

    if-eqz v14, :cond_2

    :cond_10
    move-object/from16 v14, p20

    if-eqz v14, :cond_11

    iget-object v15, v0, LD0/B;->n:Lc0/O;

    invoke-virtual {v14, v15}, Lc0/O;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_2

    :cond_11
    move-object/from16 v15, p21

    if-eqz v15, :cond_12

    iget-object v14, v0, LD0/B;->o:Le0/c;

    invoke-virtual {v15, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_12

    goto :goto_2

    :cond_12
    return-object v0

    :goto_2
    sget-object v14, LO0/j;->a:LO0/j;

    if-eqz v3, :cond_16

    instance-of v1, v3, Lc0/S;

    if-eqz v1, :cond_14

    move-object v1, v3

    check-cast v1, Lc0/S;

    iget-wide v1, v1, Lc0/S;->e:J

    invoke-static {v4, v1, v2}, LE1/b;->X(FJ)J

    move-result-wide v1

    cmp-long v3, v1, v17

    if-eqz v3, :cond_13

    new-instance v3, LO0/c;

    invoke-direct {v3, v1, v2}, LO0/c;-><init>(J)V

    goto :goto_3

    :cond_13
    move-object v3, v14

    goto :goto_3

    :cond_14
    instance-of v1, v3, Lc0/N;

    if-eqz v1, :cond_15

    new-instance v1, LO0/b;

    move-object v2, v3

    check-cast v2, Lc0/N;

    invoke-direct {v1, v2, v4}, LO0/b;-><init>(Lc0/N;F)V

    move-object v3, v1

    goto :goto_3

    :cond_15
    new-instance v0, LB1/c;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0

    :cond_16
    cmp-long v3, v1, v17

    if-eqz v3, :cond_13

    new-instance v3, LO0/c;

    invoke-direct {v3, v1, v2}, LO0/c;-><init>(J)V

    :goto_3
    iget-object v1, v0, LD0/B;->a:LO0/l;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v2, v3, LO0/b;

    if-eqz v2, :cond_18

    instance-of v4, v1, LO0/b;

    if-eqz v4, :cond_18

    new-instance v2, LO0/b;

    move-object v4, v3

    check-cast v4, LO0/b;

    check-cast v3, LO0/b;

    new-instance v14, LO0/k;

    const/4 v15, 0x0

    invoke-direct {v14, v1, v15}, LO0/k;-><init>(LO0/l;I)V

    iget v1, v3, LO0/b;->b:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v3

    if-eqz v3, :cond_17

    invoke-virtual {v14}, LO0/k;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    :cond_17
    iget-object v3, v4, LO0/b;->a:Lc0/N;

    invoke-direct {v2, v3, v1}, LO0/b;-><init>(Lc0/N;F)V

    move-object v3, v2

    goto :goto_4

    :cond_18
    if-eqz v2, :cond_19

    instance-of v4, v1, LO0/b;

    if-nez v4, :cond_19

    goto :goto_4

    :cond_19
    if-nez v2, :cond_1a

    instance-of v2, v1, LO0/b;

    if-eqz v2, :cond_1a

    move-object v3, v1

    goto :goto_4

    :cond_1a
    new-instance v2, LO0/k;

    const/4 v4, 0x1

    invoke-direct {v2, v1, v4}, LO0/k;-><init>(LO0/l;I)V

    invoke-virtual {v3, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1b

    goto :goto_4

    :cond_1b
    invoke-virtual {v2}, LO0/k;->a()Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, LO0/l;

    :goto_4
    if-nez v8, :cond_1c

    iget-object v1, v0, LD0/B;->f:LI0/l;

    goto :goto_5

    :cond_1c
    move-object v1, v8

    :goto_5
    invoke-static/range {p5 .. p6}, Lp3/l;->U(J)Z

    move-result v2

    if-nez v2, :cond_1d

    move-wide/from16 v14, p5

    goto :goto_6

    :cond_1d
    iget-wide v14, v0, LD0/B;->b:J

    :goto_6
    if-nez v5, :cond_1e

    iget-object v2, v0, LD0/B;->c:LI0/y;

    goto :goto_7

    :cond_1e
    move-object v2, v5

    :goto_7
    if-nez v6, :cond_1f

    iget-object v4, v0, LD0/B;->d:LI0/s;

    goto :goto_8

    :cond_1f
    move-object v4, v6

    :goto_8
    if-nez v7, :cond_20

    iget-object v5, v0, LD0/B;->e:LI0/t;

    goto :goto_9

    :cond_20
    move-object v5, v7

    :goto_9
    if-nez v9, :cond_21

    iget-object v6, v0, LD0/B;->g:Ljava/lang/String;

    goto :goto_a

    :cond_21
    move-object v6, v9

    :goto_a
    invoke-static/range {p12 .. p13}, Lp3/l;->U(J)Z

    move-result v7

    if-nez v7, :cond_22

    move-wide/from16 v7, p12

    goto :goto_b

    :cond_22
    iget-wide v7, v0, LD0/B;->h:J

    :goto_b
    if-nez v10, :cond_23

    iget-object v9, v0, LD0/B;->i:LO0/a;

    move-object v10, v9

    :cond_23
    if-nez v13, :cond_24

    iget-object v9, v0, LD0/B;->j:LO0/m;

    move-object v13, v9

    :cond_24
    if-nez p16, :cond_25

    iget-object v9, v0, LD0/B;->k:LK0/b;

    goto :goto_c

    :cond_25
    move-object/from16 v9, p16

    :goto_c
    cmp-long v16, v11, v17

    if-eqz v16, :cond_26

    goto :goto_d

    :cond_26
    iget-wide v11, v0, LD0/B;->l:J

    :goto_d
    move-wide/from16 p14, v11

    if-nez p19, :cond_27

    iget-object v11, v0, LD0/B;->m:LO0/h;

    goto :goto_e

    :cond_27
    move-object/from16 v11, p19

    :goto_e
    if-nez p20, :cond_28

    iget-object v12, v0, LD0/B;->n:Lc0/O;

    goto :goto_f

    :cond_28
    move-object/from16 v12, p20

    :goto_f
    if-nez p21, :cond_29

    iget-object v0, v0, LD0/B;->o:Le0/c;

    goto :goto_10

    :cond_29
    move-object/from16 v0, p21

    :goto_10
    new-instance v16, LD0/B;

    move-object/from16 p0, v16

    move-object/from16 p1, v3

    move-wide/from16 p2, v14

    move-object/from16 p4, v2

    move-object/from16 p5, v4

    move-object/from16 p6, v5

    move-object/from16 p7, v1

    move-object/from16 p8, v6

    move-wide/from16 p9, v7

    move-object/from16 p11, v10

    move-object/from16 p12, v13

    move-object/from16 p13, v9

    move-object/from16 p16, v11

    move-object/from16 p17, v12

    move-object/from16 p18, v0

    invoke-direct/range {p0 .. p18}, LD0/B;-><init>(LO0/l;JLI0/y;LI0/s;LI0/t;LI0/l;Ljava/lang/String;JLO0/a;LO0/m;LK0/b;JLO0/h;Lc0/O;Le0/c;)V

    return-object v16
.end method
