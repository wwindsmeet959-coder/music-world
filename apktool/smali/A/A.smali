.class public LA/A;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LF0/e;
.implements LN1/i;
.implements LS/n;
.implements Lj2/b;
.implements Lj2/c;
.implements LT2/f;
.implements Lm1/l;
.implements Ls0/c0;
.implements Ly1/d;


# instance fields
.field public final synthetic d:I

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 1

    iput p1, p0, LA/A;->d:I

    sparse-switch p1, :sswitch_data_0

    .line 29
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 30
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LA/A;->e:Ljava/lang/Object;

    .line 31
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LA/A;->f:Ljava/lang/Object;

    return-void

    .line 32
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 33
    new-instance p1, LL/d;

    const/16 v0, 0x10

    new-array v0, v0, [Ljava/lang/ref/Reference;

    invoke-direct {p1, v0}, LL/d;-><init>([Ljava/lang/Object;)V

    .line 34
    iput-object p1, p0, LA/A;->e:Ljava/lang/Object;

    .line 35
    new-instance p1, Ljava/lang/ref/ReferenceQueue;

    invoke-direct {p1}, Ljava/lang/ref/ReferenceQueue;-><init>()V

    iput-object p1, p0, LA/A;->f:Ljava/lang/Object;

    return-void

    .line 36
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 37
    new-instance p1, Le1/e;

    .line 38
    invoke-direct {p1, p0}, Le1/e;-><init>(LA/A;)V

    .line 39
    iput-object p1, p0, LA/A;->e:Ljava/lang/Object;

    return-void

    .line 40
    :sswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 41
    new-instance p1, LL/d;

    const/16 v0, 0x10

    new-array v0, v0, [Lu0/D;

    invoke-direct {p1, v0}, LL/d;-><init>([Ljava/lang/Object;)V

    .line 42
    iput-object p1, p0, LA/A;->e:Ljava/lang/Object;

    return-void

    .line 43
    :sswitch_3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 44
    new-instance p1, LA/A;

    const/16 v0, 0x14

    invoke-direct {p1, v0}, LA/A;-><init>(I)V

    iput-object p1, p0, LA/A;->e:Ljava/lang/Object;

    .line 45
    new-instance p1, LA/A;

    invoke-direct {p1, v0}, LA/A;-><init>(I)V

    iput-object p1, p0, LA/A;->f:Ljava/lang/Object;

    return-void

    .line 46
    :sswitch_4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 47
    sget-object p1, Lq2/g;->e:Lq2/g;

    sget-object v0, Lu0/i;->g:Lu0/i;

    invoke-static {p1, v0}, Lq2/a;->c(Lq2/g;LD2/a;)Lq2/f;

    move-result-object p1

    iput-object p1, p0, LA/A;->f:Ljava/lang/Object;

    .line 48
    new-instance p1, Lu0/d0;

    const/4 v0, 0x1

    .line 49
    invoke-direct {p1, v0}, Lu0/d0;-><init>(I)V

    .line 50
    new-instance v0, Lu0/q0;

    .line 51
    invoke-direct {v0, p1}, Ljava/util/TreeSet;-><init>(Ljava/util/Comparator;)V

    .line 52
    iput-object v0, p0, LA/A;->e:Ljava/lang/Object;

    return-void

    .line 53
    :sswitch_5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 54
    new-instance p1, LI0/E;

    const/4 v0, 0x2

    .line 55
    invoke-direct {p1, v0}, LI0/E;-><init>(I)V

    .line 56
    iput-object p1, p0, LA/A;->e:Ljava/lang/Object;

    .line 57
    new-instance p1, LH0/b;

    invoke-direct {p1}, LH0/b;-><init>()V

    iput-object p1, p0, LA/A;->f:Ljava/lang/Object;

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x3 -> :sswitch_5
        0x14 -> :sswitch_4
        0x15 -> :sswitch_3
        0x18 -> :sswitch_2
        0x1a -> :sswitch_1
        0x1b -> :sswitch_0
    .end sparse-switch
.end method

.method public constructor <init>(ILN1/j;)V
    .locals 1

    const/4 v0, 0x5

    iput v0, p0, LA/A;->d:I

    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    iput-object p2, p0, LA/A;->e:Ljava/lang/Object;

    .line 21
    new-instance p2, LN1/f;

    invoke-direct {p2, p1, p0}, LN1/f;-><init>(ILA/A;)V

    iput-object p2, p0, LA/A;->f:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(IZ)V
    .locals 0

    .line 1
    iput p1, p0, LA/A;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LF1/l;LS1/k;)V
    .locals 0

    const/4 p1, 0x6

    iput p1, p0, LA/A;->d:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p2, p0, LA/A;->e:Ljava/lang/Object;

    .line 6
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    sget-boolean p2, LS1/a;->a:Z

    if-eqz p2, :cond_0

    new-instance p1, LJ/x;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, LJ/x;-><init>(Z)V

    goto :goto_1

    :cond_0
    const/16 p2, 0x1a

    if-eq p1, p2, :cond_2

    const/16 p2, 0x1b

    if-ne p1, p2, :cond_1

    goto :goto_0

    .line 7
    :cond_1
    new-instance p1, LJ/x;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, LJ/x;-><init>(Z)V

    goto :goto_1

    .line 8
    :cond_2
    :goto_0
    new-instance p1, LS1/j;

    .line 9
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 10
    :goto_1
    iput-object p1, p0, LA/A;->f:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(LT1/l;I)V
    .locals 0

    .line 2
    iput p2, p0, LA/A;->d:I

    iput-object p1, p0, LA/A;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .locals 2

    const/4 v0, 0x0

    iput v0, p0, LA/A;->d:I

    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LA/A;->e:Ljava/lang/Object;

    .line 23
    sget-object p1, Lq2/g;->e:Lq2/g;

    new-instance v0, LA/z;

    const/4 v1, 0x0

    invoke-direct {v0, v1, p0}, LA/z;-><init>(ILjava/lang/Object;)V

    invoke-static {p1, v0}, Lq2/a;->c(Lq2/g;LD2/a;)Lq2/f;

    move-result-object p1

    iput-object p1, p0, LA/A;->f:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 3
    iput p3, p0, LA/A;->d:I

    iput-object p1, p0, LA/A;->e:Ljava/lang/Object;

    iput-object p2, p0, LA/A;->f:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const/16 v0, 0x1d

    iput v0, p0, LA/A;->d:I

    const-string v0, "query"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v0, 0x0

    .line 18
    invoke-direct {p0, p1, v0}, LA/A;-><init>(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 1

    const/16 v0, 0x1d

    iput v0, p0, LA/A;->d:I

    const-string v0, "query"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    iput-object p1, p0, LA/A;->e:Ljava/lang/Object;

    .line 13
    iput-object p2, p0, LA/A;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lu0/D;Ls0/H;)V
    .locals 1

    const/16 v0, 0x16

    iput v0, p0, LA/A;->d:I

    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LA/A;->e:Ljava/lang/Object;

    .line 15
    sget-object p1, LJ/W;->i:LJ/W;

    .line 16
    invoke-static {p2, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    .line 17
    iput-object p1, p0, LA/A;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lv/v;)V
    .locals 1

    const/16 v0, 0x19

    iput v0, p0, LA/A;->d:I

    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    iput-object p1, p0, LA/A;->e:Ljava/lang/Object;

    .line 28
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, LA/A;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lv0/D;)V
    .locals 1

    const/16 v0, 0x1a

    iput v0, p0, LA/A;->d:I

    .line 58
    iput-object p1, p0, LA/A;->f:Ljava/lang/Object;

    const/16 p1, 0x1a

    invoke-direct {p0, p1}, LA/A;-><init>(I)V

    return-void
.end method

.method public constructor <init>([Ljava/lang/String;LS2/e;)V
    .locals 1

    const/16 v0, 0xe

    iput v0, p0, LA/A;->d:I

    iput-object p2, p0, LA/A;->f:Ljava/lang/Object;

    const/16 p2, 0xe

    .line 24
    iput p2, p0, LA/A;->d:I

    const-string p2, "tables"

    invoke-static {p2, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 25
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LA/A;->e:Ljava/lang/Object;

    return-void
.end method

.method public static v(Lu0/D;)V
    .locals 10

    iget-object v0, p0, Lu0/D;->z:Lu0/K;

    iget v1, v0, Lu0/K;->c:I

    const/4 v2, 0x1

    const/4 v3, 0x5

    const/4 v4, 0x0

    if-ne v1, v3, :cond_a

    iget-boolean v1, v0, Lu0/K;->e:Z

    if-nez v1, :cond_a

    iget-boolean v0, v0, Lu0/K;->d:Z

    if-nez v0, :cond_a

    iget-boolean v0, p0, Lu0/D;->G:Z

    if-eqz v0, :cond_0

    goto/16 :goto_5

    :cond_0
    invoke-virtual {p0}, Lu0/D;->E()Z

    move-result v0

    if-nez v0, :cond_1

    goto/16 :goto_5

    :cond_1
    iget-object v0, p0, Lu0/D;->y:LJ/t;

    iget-object v0, v0, LJ/t;->f:Ljava/lang/Object;

    check-cast v0, LV/p;

    iget v1, v0, LV/p;->g:I

    const/16 v3, 0x100

    and-int/2addr v1, v3

    if-eqz v1, :cond_a

    :goto_0
    if-eqz v0, :cond_a

    iget v1, v0, LV/p;->f:I

    and-int/2addr v1, v3

    if-eqz v1, :cond_9

    const/4 v1, 0x0

    move-object v5, v0

    move-object v6, v1

    :goto_1
    if-eqz v5, :cond_9

    instance-of v7, v5, Lu0/p;

    if-eqz v7, :cond_2

    check-cast v5, Lu0/p;

    invoke-static {v5, v3}, Lu0/f;->t(Lu0/m;I)Lu0/Z;

    move-result-object v7

    invoke-interface {v5, v7}, Lu0/p;->h(Lu0/Z;)V

    goto :goto_4

    :cond_2
    iget v7, v5, LV/p;->f:I

    and-int/2addr v7, v3

    if-eqz v7, :cond_8

    instance-of v7, v5, Lu0/n;

    if-eqz v7, :cond_8

    move-object v7, v5

    check-cast v7, Lu0/n;

    iget-object v7, v7, Lu0/n;->r:LV/p;

    move v8, v4

    :goto_2
    if-eqz v7, :cond_7

    iget v9, v7, LV/p;->f:I

    and-int/2addr v9, v3

    if-eqz v9, :cond_6

    add-int/lit8 v8, v8, 0x1

    if-ne v8, v2, :cond_3

    move-object v5, v7

    goto :goto_3

    :cond_3
    if-nez v6, :cond_4

    new-instance v6, LL/d;

    const/16 v9, 0x10

    new-array v9, v9, [LV/p;

    invoke-direct {v6, v9}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_4
    if-eqz v5, :cond_5

    invoke-virtual {v6, v5}, LL/d;->c(Ljava/lang/Object;)V

    move-object v5, v1

    :cond_5
    invoke-virtual {v6, v7}, LL/d;->c(Ljava/lang/Object;)V

    :cond_6
    :goto_3
    iget-object v7, v7, LV/p;->i:LV/p;

    goto :goto_2

    :cond_7
    if-ne v8, v2, :cond_8

    goto :goto_1

    :cond_8
    :goto_4
    invoke-static {v6}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v5

    goto :goto_1

    :cond_9
    iget v1, v0, LV/p;->g:I

    and-int/2addr v1, v3

    if-eqz v1, :cond_a

    iget-object v0, v0, LV/p;->i:LV/p;

    goto :goto_0

    :cond_a
    :goto_5
    iput-boolean v4, p0, Lu0/D;->F:Z

    invoke-virtual {p0}, Lu0/D;->v()LL/d;

    move-result-object p0

    iget v0, p0, LL/d;->f:I

    if-lez v0, :cond_c

    iget-object p0, p0, LL/d;->d:[Ljava/lang/Object;

    :cond_b
    aget-object v1, p0, v4

    check-cast v1, Lu0/D;

    invoke-static {v1}, LA/A;->v(Lu0/D;)V

    add-int/2addr v4, v2

    if-lt v4, v0, :cond_b

    :cond_c
    return-void
.end method

.method public static w(LP1/i;Ljava/lang/Throwable;)LP1/e;
    .locals 4

    new-instance v0, LP1/e;

    instance-of v1, p1, LP1/l;

    if-eqz v1, :cond_0

    iget-object v1, p0, LP1/i;->B:LP1/c;

    iget-object v2, v1, LP1/c;->l:Landroid/graphics/drawable/Drawable;

    sget-object v3, LS1/d;->a:LP1/c;

    if-nez v2, :cond_1

    iget-object v2, v1, LP1/c;->k:Landroid/graphics/drawable/Drawable;

    goto :goto_0

    :cond_0
    iget-object v1, p0, LP1/i;->B:LP1/c;

    iget-object v2, v1, LP1/c;->k:Landroid/graphics/drawable/Drawable;

    sget-object v1, LS1/d;->a:LP1/c;

    :cond_1
    :goto_0
    invoke-direct {v0, v2, p0, p1}, LP1/e;-><init>(Landroid/graphics/drawable/Drawable;LP1/i;Ljava/lang/Throwable;)V

    return-object v0
.end method


# virtual methods
.method public A(LP1/i;LQ1/g;)LP1/m;
    .locals 19

    move-object/from16 v0, p1

    move-object/from16 v4, p2

    iget-object v1, v0, LP1/i;->h:Lr2/t;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    iget-object v2, v0, LP1/i;->f:Landroid/graphics/Bitmap$Config;

    if-ne v2, v1, :cond_2

    if-ne v2, v1, :cond_0

    iget-boolean v1, v0, LP1/i;->m:Z

    if-nez v1, :cond_0

    move-object/from16 v15, p0

    goto :goto_0

    :cond_0
    move-object/from16 v15, p0

    iget-object v1, v15, LA/A;->f:Ljava/lang/Object;

    check-cast v1, LS1/h;

    invoke-interface {v1, v4}, LS1/h;->b(LQ1/g;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    :goto_0
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    move-object v2, v1

    goto :goto_1

    :cond_2
    move-object/from16 v15, p0

    :goto_1
    iget-object v1, v4, LQ1/g;->a:Landroid/support/v4/media/session/b;

    sget-object v3, LQ1/b;->i:LQ1/b;

    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    iget-object v1, v4, LQ1/g;->b:Landroid/support/v4/media/session/b;

    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    goto :goto_3

    :cond_3
    iget-object v1, v0, LP1/i;->y:LQ1/f;

    :goto_2
    move-object v5, v1

    goto :goto_4

    :cond_4
    :goto_3
    sget-object v1, LQ1/f;->e:LQ1/f;

    goto :goto_2

    :goto_4
    iget-boolean v1, v0, LP1/i;->n:Z

    if-eqz v1, :cond_5

    iget-object v1, v0, LP1/i;->h:Lr2/t;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Landroid/graphics/Bitmap$Config;->ALPHA_8:Landroid/graphics/Bitmap$Config;

    if-eq v2, v1, :cond_5

    const/4 v1, 0x1

    :goto_5
    move v7, v1

    goto :goto_6

    :cond_5
    const/4 v1, 0x0

    goto :goto_5

    :goto_6
    new-instance v16, LP1/m;

    invoke-static/range {p1 .. p1}, LS1/d;->a(LP1/i;)Z

    move-result v6

    iget-object v11, v0, LP1/i;->k:LP1/q;

    iget-object v12, v0, LP1/i;->z:LP1/o;

    iget-object v14, v0, LP1/i;->q:LP1/b;

    iget-object v13, v0, LP1/i;->r:LP1/b;

    iget-object v1, v0, LP1/i;->a:Landroid/content/Context;

    const/4 v3, 0x0

    iget-boolean v8, v0, LP1/i;->o:Z

    iget-object v9, v0, LP1/i;->e:Ljava/lang/String;

    iget-object v10, v0, LP1/i;->j:Lh3/m;

    iget-object v0, v0, LP1/i;->p:LP1/b;

    move-object/from16 v17, v0

    move-object/from16 v0, v16

    move-object/from16 v4, p2

    move-object/from16 v18, v13

    move-object/from16 v13, v17

    move-object/from16 v15, v18

    invoke-direct/range {v0 .. v15}, LP1/m;-><init>(Landroid/content/Context;Landroid/graphics/Bitmap$Config;Landroid/graphics/ColorSpace;LQ1/g;LQ1/f;ZZZLjava/lang/String;Lh3/m;LP1/q;LP1/o;LP1/b;LP1/b;LP1/b;)V

    return-object v16
.end method

.method public B(Lu0/D;)Z
    .locals 1

    invoke-virtual {p1}, Lu0/D;->D()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, Lu0/q0;

    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->remove(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    const-string p1, "DepthSortedSet.remove called on an unattached node"

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public C(LP1/m;)LP1/m;
    .locals 24

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    iget-object v2, v0, LP1/m;->b:Landroid/graphics/Bitmap$Config;

    iget-object v3, v0, LP1/m;->o:LP1/b;

    sget-object v4, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-ne v2, v4, :cond_0

    move v4, v6

    goto :goto_0

    :cond_0
    move v4, v5

    :goto_0
    if-eqz v4, :cond_2

    iget-object v4, v1, LA/A;->f:Ljava/lang/Object;

    check-cast v4, LS1/h;

    invoke-interface {v4}, LS1/h;->a()Z

    move-result v4

    if-eqz v4, :cond_1

    goto :goto_1

    :cond_1
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    move-object v9, v2

    move v5, v6

    goto :goto_2

    :cond_2
    :goto_1
    move-object v9, v2

    :goto_2
    iget-object v2, v0, LP1/m;->o:LP1/b;

    iget-boolean v2, v2, LP1/b;->d:Z

    if-eqz v2, :cond_3

    iget-object v2, v1, LA/A;->e:Ljava/lang/Object;

    check-cast v2, LS1/k;

    monitor-enter v2

    :try_start_0
    invoke-virtual {v2}, LS1/k;->a()V

    iget-boolean v4, v2, LS1/k;->h:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    if-nez v4, :cond_3

    sget-object v3, LP1/b;->g:LP1/b;

    move-object/from16 v22, v3

    goto :goto_3

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :cond_3
    move-object/from16 v22, v3

    move v6, v5

    :goto_3
    if-eqz v6, :cond_4

    iget-object v8, v0, LP1/m;->a:Landroid/content/Context;

    iget-object v10, v0, LP1/m;->c:Landroid/graphics/ColorSpace;

    iget-object v11, v0, LP1/m;->d:LQ1/g;

    iget-object v12, v0, LP1/m;->e:LQ1/f;

    iget-boolean v13, v0, LP1/m;->f:Z

    iget-boolean v14, v0, LP1/m;->g:Z

    iget-boolean v15, v0, LP1/m;->h:Z

    iget-object v2, v0, LP1/m;->i:Ljava/lang/String;

    iget-object v3, v0, LP1/m;->j:Lh3/m;

    iget-object v4, v0, LP1/m;->k:LP1/q;

    iget-object v5, v0, LP1/m;->l:LP1/o;

    iget-object v6, v0, LP1/m;->m:LP1/b;

    iget-object v0, v0, LP1/m;->n:LP1/b;

    new-instance v23, LP1/m;

    move-object/from16 v7, v23

    move-object/from16 v16, v2

    move-object/from16 v17, v3

    move-object/from16 v18, v4

    move-object/from16 v19, v5

    move-object/from16 v20, v6

    move-object/from16 v21, v0

    invoke-direct/range {v7 .. v22}, LP1/m;-><init>(Landroid/content/Context;Landroid/graphics/Bitmap$Config;Landroid/graphics/ColorSpace;LQ1/g;LQ1/f;ZZZLjava/lang/String;Lh3/m;LP1/q;LP1/o;LP1/b;LP1/b;LP1/b;)V

    return-object v23

    :cond_4
    return-object v0
.end method

.method public D(I)I
    .locals 3

    :cond_0
    iget-object v0, p0, LA/A;->f:Ljava/lang/Object;

    check-cast v0, LF0/f;

    invoke-virtual {v0, p1}, LF0/f;->a(I)V

    iget-object v0, v0, LF0/f;->e:Ljava/lang/Object;

    check-cast v0, Ljava/text/BreakIterator;

    invoke-virtual {v0, p1}, Ljava/text/BreakIterator;->following(I)I

    move-result p1

    const/4 v0, -0x1

    if-eq p1, v0, :cond_2

    iget-object v1, p0, LA/A;->e:Ljava/lang/Object;

    check-cast v1, Ljava/lang/CharSequence;

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-ne p1, v2, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {v1, p1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    invoke-static {v0}, Ljava/lang/Character;->isWhitespace(C)Z

    move-result v0

    if-nez v0, :cond_0

    return p1

    :cond_2
    :goto_0
    return v0
.end method

.method public F(I)I
    .locals 2

    :cond_0
    iget-object v0, p0, LA/A;->f:Ljava/lang/Object;

    check-cast v0, LF0/f;

    invoke-virtual {v0, p1}, LF0/f;->a(I)V

    iget-object v0, v0, LF0/f;->e:Ljava/lang/Object;

    check-cast v0, Ljava/text/BreakIterator;

    invoke-virtual {v0, p1}, Ljava/text/BreakIterator;->preceding(I)I

    move-result p1

    const/4 v0, -0x1

    if-eq p1, v0, :cond_1

    if-eqz p1, :cond_1

    add-int/lit8 v0, p1, -0x1

    iget-object v1, p0, LA/A;->e:Ljava/lang/Object;

    check-cast v1, Ljava/lang/CharSequence;

    invoke-interface {v1, v0}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    invoke-static {v0}, Ljava/lang/Character;->isWhitespace(C)Z

    move-result v0

    if-nez v0, :cond_0

    return p1

    :cond_1
    return v0
.end method

.method public a(LN1/b;)LN1/c;
    .locals 2

    iget-object v0, p0, LA/A;->f:Ljava/lang/Object;

    check-cast v0, LN1/f;

    invoke-virtual {v0, p1}, Ll/p;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LN1/e;

    if-eqz p1, :cond_0

    new-instance v0, LN1/c;

    iget-object v1, p1, LN1/e;->a:Landroid/graphics/Bitmap;

    iget-object p1, p1, LN1/e;->b:Ljava/util/Map;

    invoke-direct {v0, v1, p1}, LN1/c;-><init>(Landroid/graphics/Bitmap;Ljava/util/Map;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public b(I)V
    .locals 2

    const/16 v0, 0x28

    if-lt p1, v0, :cond_0

    const/4 p1, -0x1

    iget-object v0, p0, LA/A;->f:Ljava/lang/Object;

    check-cast v0, LN1/f;

    invoke-virtual {v0, p1}, Ll/p;->f(I)V

    goto :goto_0

    :cond_0
    const/16 v0, 0xa

    if-gt v0, p1, :cond_1

    const/16 v0, 0x14

    if-ge p1, v0, :cond_1

    iget-object p1, p0, LA/A;->f:Ljava/lang/Object;

    check-cast p1, LN1/f;

    iget-object v0, p1, Ll/p;->c:LI0/E;

    monitor-enter v0

    :try_start_0
    iget v1, p1, Ll/p;->d:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    div-int/lit8 v1, v1, 0x2

    invoke-virtual {p1, v1}, Ll/p;->f(I)V

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1

    :cond_1
    :goto_0
    return-void
.end method

.method public c(LS/b;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, LD2/e;

    invoke-interface {v0, p1, p2}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public collect(LT2/g;Lu2/d;)Ljava/lang/Object;
    .locals 7

    iget v0, p0, LA/A;->d:I

    packed-switch v0, :pswitch_data_0

    instance-of v0, p2, LT2/n;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LT2/n;

    iget v1, v0, LT2/n;->e:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LT2/n;->e:I

    goto :goto_0

    :cond_0
    new-instance v0, LT2/n;

    invoke-direct {v0, p0, p2}, LT2/n;-><init>(LA/A;Lu2/d;)V

    :goto_0
    iget-object p2, v0, LT2/n;->d:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LT2/n;->e:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LT2/n;->g:LC/J;

    :try_start_0
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_0
    .catch LU2/a; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    move-exception p2

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p2, p0, LA/A;->e:Ljava/lang/Object;

    check-cast p2, LT2/Q;

    new-instance v2, LC/J;

    iget-object v4, p0, LA/A;->f:Ljava/lang/Object;

    check-cast v4, Lh1/v;

    const/4 v5, 0x3

    invoke-direct {v2, v4, p1, v5}, LC/J;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    :try_start_1
    iput-object v2, v0, LT2/n;->g:LC/J;

    iput v3, v0, LT2/n;->e:I

    invoke-virtual {p2, v2, v0}, LT2/Q;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;
    :try_end_1
    .catch LU2/a; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_4

    :goto_1
    move-object p1, v2

    goto :goto_2

    :catch_1
    move-exception p2

    goto :goto_1

    :goto_2
    iget-object v0, p2, LU2/a;->d:LT2/g;

    if-ne v0, p1, :cond_3

    :goto_3
    sget-object v1, Lq2/y;->a:Lq2/y;

    :goto_4
    return-object v1

    :cond_3
    throw p2

    :pswitch_0
    new-instance v0, LE2/s;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, LT2/d;

    iget-object v2, p0, LA/A;->f:Ljava/lang/Object;

    check-cast v2, LT2/M;

    invoke-direct {v1, v0, p1, v2}, LT2/d;-><init>(LE2/s;LT2/g;LD2/e;)V

    iget-object p1, p0, LA/A;->e:Ljava/lang/Object;

    check-cast p1, LU2/o;

    invoke-virtual {p1, v1, p2}, LU2/i;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_4

    goto :goto_5

    :cond_4
    sget-object p1, Lq2/y;->a:Lq2/y;

    :goto_5
    return-object p1

    :pswitch_1
    instance-of v0, p2, LT2/l;

    if-eqz v0, :cond_5

    move-object v0, p2

    check-cast v0, LT2/l;

    iget v1, v0, LT2/l;->e:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_5

    sub-int/2addr v1, v2

    iput v1, v0, LT2/l;->e:I

    goto :goto_6

    :cond_5
    new-instance v0, LT2/l;

    invoke-direct {v0, p0, p2}, LT2/l;-><init>(LA/A;Lu2/d;)V

    :goto_6
    iget-object p2, v0, LT2/l;->d:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, LT2/l;->e:I

    sget-object v3, Lq2/y;->a:Lq2/y;

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_8

    if-eq v2, v5, :cond_7

    if-ne v2, v4, :cond_6

    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_8

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    iget-object p1, v0, LT2/l;->i:LU2/t;

    iget-object v2, v0, LT2/l;->h:LT2/g;

    iget-object v5, v0, LT2/l;->g:LA/A;

    :try_start_2
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_7

    :catchall_0
    move-exception p2

    goto :goto_b

    :cond_8
    invoke-static {p2}, Lq2/a;->e(Ljava/lang/Object;)V

    new-instance p2, LU2/t;

    invoke-interface {v0}, Lu2/d;->getContext()Lu2/i;

    move-result-object v2

    invoke-direct {p2, p1, v2}, LU2/t;-><init>(LT2/g;Lu2/i;)V

    :try_start_3
    iget-object v2, p0, LA/A;->e:Ljava/lang/Object;

    check-cast v2, Lh1/o;

    iput-object p0, v0, LT2/l;->g:LA/A;

    iput-object p1, v0, LT2/l;->h:LT2/g;

    iput-object p2, v0, LT2/l;->i:LU2/t;

    iput v5, v0, LT2/l;->e:I

    invoke-virtual {v2, p2, v0}, Lh1/o;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-ne v3, v1, :cond_9

    goto :goto_9

    :cond_9
    move-object v5, p0

    move-object v2, p1

    move-object p1, p2

    :goto_7
    invoke-virtual {p1}, Lw2/c;->releaseIntercepted()V

    iget-object p1, v5, LA/A;->f:Ljava/lang/Object;

    check-cast p1, LA/G;

    const/4 p2, 0x0

    iput-object p2, v0, LT2/l;->g:LA/A;

    iput-object p2, v0, LT2/l;->h:LT2/g;

    iput-object p2, v0, LT2/l;->i:LU2/t;

    iput v4, v0, LT2/l;->e:I

    invoke-virtual {p1, v2, v0}, LA/G;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_a

    goto :goto_9

    :cond_a
    :goto_8
    move-object v1, v3

    :goto_9
    return-object v1

    :goto_a
    move-object v6, p2

    move-object p2, p1

    move-object p1, v6

    goto :goto_b

    :catchall_1
    move-exception p1

    goto :goto_a

    :goto_b
    invoke-virtual {p1}, Lw2/c;->releaseIntercepted()V

    throw p2

    nop

    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public d()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, Lm1/t;

    return-object v0
.end method

.method public f()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public h(LN1/b;Landroid/graphics/Bitmap;Ljava/util/Map;)V
    .locals 6

    invoke-static {p2}, LE1/b;->I(Landroid/graphics/Bitmap;)I

    move-result v0

    iget-object v1, p0, LA/A;->f:Ljava/lang/Object;

    check-cast v1, LN1/f;

    iget-object v2, v1, Ll/p;->c:LI0/E;

    monitor-enter v2

    :try_start_0
    iget v1, v1, Ll/p;->a:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    monitor-exit v2

    if-gt v0, v1, :cond_0

    iget-object v1, p0, LA/A;->f:Ljava/lang/Object;

    check-cast v1, LN1/f;

    new-instance v2, LN1/e;

    invoke-direct {v2, p2, p3, v0}, LN1/e;-><init>(Landroid/graphics/Bitmap;Ljava/util/Map;I)V

    invoke-virtual {v1, p1, v2}, Ll/p;->c(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    iget-object v1, p0, LA/A;->f:Ljava/lang/Object;

    check-cast v1, LN1/f;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v1, Ll/p;->c:LI0/E;

    monitor-enter v2

    :try_start_1
    iget-object v3, v1, Ll/p;->b:LP1/n;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v3, v3, LP1/n;->a:Ljava/util/LinkedHashMap;

    invoke-virtual {v3, p1}, Ljava/util/AbstractMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-eqz v3, :cond_1

    iget v4, v1, Ll/p;->d:I

    invoke-virtual {v1, p1, v3}, Ll/p;->d(Ljava/lang/Object;Ljava/lang/Object;)I

    move-result v5

    sub-int/2addr v4, v5

    iput v4, v1, Ll/p;->d:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_0
    monitor-exit v2

    if-eqz v3, :cond_2

    const/4 v2, 0x0

    invoke-virtual {v1, p1, v3, v2}, LN1/f;->a(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_2
    iget-object v1, p0, LA/A;->e:Ljava/lang/Object;

    check-cast v1, LN1/j;

    invoke-interface {v1, p1, p2, p3, v0}, LN1/j;->d(LN1/b;Landroid/graphics/Bitmap;Ljava/util/Map;I)V

    :goto_1
    return-void

    :goto_2
    monitor-exit v2

    throw p1

    :catchall_1
    move-exception p1

    monitor-exit v2

    throw p1
.end method

.method public i(Ly1/c;)V
    .locals 5

    iget-object v0, p0, LA/A;->f:Ljava/lang/Object;

    check-cast v0, [Ljava/lang/Object;

    if-nez v0, :cond_0

    goto/16 :goto_2

    :cond_0
    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_c

    aget-object v3, v0, v2

    add-int/lit8 v2, v2, 0x1

    if-nez v3, :cond_1

    invoke-interface {p1, v2}, Ly1/c;->s(I)V

    goto :goto_0

    :cond_1
    instance-of v4, v3, [B

    if-eqz v4, :cond_2

    check-cast v3, [B

    invoke-interface {p1, v2, v3}, Ly1/c;->J(I[B)V

    goto :goto_0

    :cond_2
    instance-of v4, v3, Ljava/lang/Float;

    if-eqz v4, :cond_3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    float-to-double v3, v3

    invoke-interface {p1, v2, v3, v4}, Ly1/c;->t(ID)V

    goto :goto_0

    :cond_3
    instance-of v4, v3, Ljava/lang/Double;

    if-eqz v4, :cond_4

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v3

    invoke-interface {p1, v2, v3, v4}, Ly1/c;->t(ID)V

    goto :goto_0

    :cond_4
    instance-of v4, v3, Ljava/lang/Long;

    if-eqz v4, :cond_5

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    move-result-wide v3

    invoke-interface {p1, v2, v3, v4}, Ly1/c;->E(IJ)V

    goto :goto_0

    :cond_5
    instance-of v4, v3, Ljava/lang/Integer;

    if-eqz v4, :cond_6

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    int-to-long v3, v3

    invoke-interface {p1, v2, v3, v4}, Ly1/c;->E(IJ)V

    goto :goto_0

    :cond_6
    instance-of v4, v3, Ljava/lang/Short;

    if-eqz v4, :cond_7

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->shortValue()S

    move-result v3

    int-to-long v3, v3

    invoke-interface {p1, v2, v3, v4}, Ly1/c;->E(IJ)V

    goto :goto_0

    :cond_7
    instance-of v4, v3, Ljava/lang/Byte;

    if-eqz v4, :cond_8

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->byteValue()B

    move-result v3

    int-to-long v3, v3

    invoke-interface {p1, v2, v3, v4}, Ly1/c;->E(IJ)V

    goto :goto_0

    :cond_8
    instance-of v4, v3, Ljava/lang/String;

    if-eqz v4, :cond_9

    check-cast v3, Ljava/lang/String;

    invoke-interface {p1, v2, v3}, Ly1/c;->h(ILjava/lang/String;)V

    goto :goto_0

    :cond_9
    instance-of v4, v3, Ljava/lang/Boolean;

    if-eqz v4, :cond_b

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_a

    const-wide/16 v3, 0x1

    goto :goto_1

    :cond_a
    const-wide/16 v3, 0x0

    :goto_1
    invoke-interface {p1, v2, v3, v4}, Ly1/c;->E(IJ)V

    goto/16 :goto_0

    :cond_b
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Cannot bind "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " at index "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_c
    :goto_2
    return-void
.end method

.method public k(Ljava/lang/CharSequence;IILm1/q;)Z
    .locals 3

    iget v0, p4, Lm1/q;->c:I

    and-int/lit8 v0, v0, 0x4

    const/4 v1, 0x1

    if-lez v0, :cond_0

    return v1

    :cond_0
    iget-object v0, p0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, Lm1/t;

    if-nez v0, :cond_2

    new-instance v0, Lm1/t;

    instance-of v2, p1, Landroid/text/Spannable;

    if-eqz v2, :cond_1

    check-cast p1, Landroid/text/Spannable;

    goto :goto_0

    :cond_1
    new-instance v2, Landroid/text/SpannableString;

    invoke-direct {v2, p1}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    move-object p1, v2

    :goto_0
    invoke-direct {v0, p1}, Lm1/t;-><init>(Landroid/text/Spannable;)V

    iput-object v0, p0, LA/A;->e:Ljava/lang/Object;

    :cond_2
    iget-object p1, p0, LA/A;->f:Ljava/lang/Object;

    check-cast p1, LI0/E;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Lm1/r;

    invoke-direct {p1, p4}, Lm1/r;-><init>(Lm1/q;)V

    iget-object p4, p0, LA/A;->e:Ljava/lang/Object;

    check-cast p4, Lm1/t;

    const/16 v0, 0x21

    invoke-virtual {p4, p1, p2, p3, v0}, Lm1/t;->setSpan(Ljava/lang/Object;III)V

    return v1
.end method

.method public l(Ls0/b0;)V
    .locals 4

    iget-object v0, p0, LA/A;->f:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->clear()V

    iget-object p1, p1, Ls0/b0;->d:Ljava/util/Set;

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    iget-object v2, p0, LA/A;->e:Ljava/lang/Object;

    check-cast v2, Lv/v;

    invoke-virtual {v2, v1}, Lv/v;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    goto :goto_1

    :cond_0
    const/4 v2, 0x0

    :goto_1
    const/4 v3, 0x7

    if-ne v2, v3, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    :cond_1
    add-int/lit8 v2, v2, 0x1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_2
    return-void
.end method

.method public m(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, Lv/v;

    invoke-virtual {v0, p1}, Lv/v;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, p2}, Lv/v;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    invoke-static {p1, p2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public n(I)I
    .locals 1

    :cond_0
    iget-object v0, p0, LA/A;->f:Ljava/lang/Object;

    check-cast v0, LF0/f;

    invoke-virtual {v0, p1}, LF0/f;->a(I)V

    iget-object v0, v0, LF0/f;->e:Ljava/lang/Object;

    check-cast v0, Ljava/text/BreakIterator;

    invoke-virtual {v0, p1}, Ljava/text/BreakIterator;->preceding(I)I

    move-result p1

    const/4 v0, -0x1

    if-ne p1, v0, :cond_1

    return v0

    :cond_1
    iget-object v0, p0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/CharSequence;

    invoke-interface {v0, p1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    invoke-static {v0}, Ljava/lang/Character;->isWhitespace(C)Z

    move-result v0

    if-nez v0, :cond_0

    return p1
.end method

.method public o(J)Z
    .locals 7

    iget-object v0, p0, LA/A;->f:Ljava/lang/Object;

    check-cast v0, LA/A;

    iget-object v0, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_1

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, Lo0/u;

    iget-wide v5, v5, Lo0/u;->a:J

    invoke-static {v5, v6, p1, p2}, Lo0/r;->a(JJ)Z

    move-result v5

    if-eqz v5, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    const/4 v4, 0x0

    :goto_1
    check-cast v4, Lo0/u;

    if-eqz v4, :cond_2

    iget-boolean v2, v4, Lo0/u;->h:Z

    :cond_2
    return v2
.end method

.method public p(I)I
    .locals 2

    :cond_0
    iget-object v0, p0, LA/A;->f:Ljava/lang/Object;

    check-cast v0, LF0/f;

    invoke-virtual {v0, p1}, LF0/f;->a(I)V

    iget-object v0, v0, LF0/f;->e:Ljava/lang/Object;

    check-cast v0, Ljava/text/BreakIterator;

    invoke-virtual {v0, p1}, Ljava/text/BreakIterator;->following(I)I

    move-result p1

    const/4 v0, -0x1

    if-ne p1, v0, :cond_1

    return v0

    :cond_1
    add-int/lit8 v0, p1, -0x1

    iget-object v1, p0, LA/A;->e:Ljava/lang/Object;

    check-cast v1, Ljava/lang/CharSequence;

    invoke-interface {v1, v0}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    invoke-static {v0}, Ljava/lang/Character;->isWhitespace(C)Z

    move-result v0

    if-nez v0, :cond_0

    return p1
.end method

.method public q(Lu0/D;)V
    .locals 1

    invoke-virtual {p1}, Lu0/D;->D()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, Lu0/q0;

    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    const-string p1, "DepthSortedSet.add called on an unattached node"

    invoke-static {p1}, Ld1/r;->r(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public r(Lu0/D;Z)V
    .locals 2

    iget-object v0, p0, LA/A;->f:Ljava/lang/Object;

    check-cast v0, LA/A;

    iget-object v1, p0, LA/A;->e:Ljava/lang/Object;

    check-cast v1, LA/A;

    if-eqz p2, :cond_0

    invoke-virtual {v1, p1}, LA/A;->q(Lu0/D;)V

    invoke-virtual {v0, p1}, LA/A;->q(Lu0/D;)V

    goto :goto_0

    :cond_0
    iget-object p2, v1, LA/A;->e:Ljava/lang/Object;

    check-cast p2, Lu0/q0;

    invoke-virtual {p2, p1}, Ljava/util/AbstractCollection;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1

    invoke-virtual {v0, p1}, LA/A;->q(Lu0/D;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public s(Ljava/util/List;)LJ0/w;
    .locals 7

    const/4 v0, 0x0

    :try_start_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    const/4 v2, 0x0

    move-object v3, v0

    :goto_0
    if-ge v2, v1, :cond_0

    :try_start_1
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LJ0/i;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :try_start_2
    iget-object v3, p0, LA/A;->f:Ljava/lang/Object;

    check-cast v3, LJ0/j;

    invoke-interface {v4, v3}, LJ0/i;->a(LJ0/j;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    add-int/lit8 v2, v2, 0x1

    move-object v3, v4

    goto :goto_0

    :catch_0
    move-exception v0

    move-object v3, v4

    goto :goto_2

    :catch_1
    move-exception v0

    goto :goto_2

    :cond_0
    iget-object p1, p0, LA/A;->f:Ljava/lang/Object;

    check-cast p1, LJ0/j;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LD0/g;

    iget-object p1, p1, LJ0/j;->a:LF0/f;

    invoke-virtual {p1}, LF0/f;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v2, 0x6

    invoke-direct {v1, p1, v0, v2}, LD0/g;-><init>(Ljava/lang/String;Ljava/util/ArrayList;I)V

    iget-object p1, p0, LA/A;->f:Ljava/lang/Object;

    check-cast p1, LJ0/j;

    iget v2, p1, LJ0/j;->b:I

    iget p1, p1, LJ0/j;->c:I

    invoke-static {v2, p1}, Lm0/d;->p(II)J

    move-result-wide v2

    new-instance p1, LD0/I;

    invoke-direct {p1, v2, v3}, LD0/I;-><init>(J)V

    iget-object v4, p0, LA/A;->e:Ljava/lang/Object;

    check-cast v4, LJ0/w;

    iget-wide v4, v4, LJ0/w;->b:J

    invoke-static {v4, v5}, LD0/I;->f(J)Z

    move-result v4

    if-nez v4, :cond_1

    move-object v0, p1

    :cond_1
    if-eqz v0, :cond_2

    iget-wide v2, v0, LD0/I;->a:J

    goto :goto_1

    :cond_2
    invoke-static {v2, v3}, LD0/I;->d(J)I

    move-result p1

    invoke-static {v2, v3}, LD0/I;->e(J)I

    move-result v0

    invoke-static {p1, v0}, Lm0/d;->p(II)J

    move-result-wide v2

    :goto_1
    iget-object p1, p0, LA/A;->f:Ljava/lang/Object;

    check-cast p1, LJ0/j;

    invoke-virtual {p1}, LJ0/j;->c()LD0/I;

    move-result-object p1

    new-instance v0, LJ0/w;

    invoke-direct {v0, v1, v2, v3, p1}, LJ0/w;-><init>(LD0/g;JLD0/I;)V

    iput-object v0, p0, LA/A;->e:Ljava/lang/Object;

    return-object v0

    :catch_2
    move-exception v1

    move-object v3, v0

    move-object v0, v1

    :goto_2
    new-instance v1, Ljava/lang/RuntimeException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Error while applying EditCommand batch to buffer (length="

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v5, p0, LA/A;->f:Ljava/lang/Object;

    check-cast v5, LJ0/j;

    iget-object v5, v5, LJ0/j;->a:LF0/f;

    invoke-virtual {v5}, LF0/f;->b()I

    move-result v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v5, ", composition="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, LA/A;->f:Ljava/lang/Object;

    check-cast v5, LJ0/j;

    invoke-virtual {v5}, LJ0/j;->c()LD0/I;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, ", selection="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, LA/A;->f:Ljava/lang/Object;

    check-cast v5, LJ0/j;

    iget v6, v5, LJ0/j;->b:I

    iget v5, v5, LJ0/j;->c:I

    invoke-static {v6, v5}, Lm0/d;->p(II)J

    move-result-wide v5

    invoke-static {v5, v6}, LD0/I;->g(J)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, "):"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v4, 0xa

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    new-instance v4, LA/w;

    const/16 v5, 0x9

    invoke-direct {v4, v3, p0, v5}, LA/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    const/16 v3, 0x3c

    invoke-static {p1, v2, v4, v3}, Lr2/l;->L(Ljava/util/List;Ljava/lang/StringBuilder;LA/w;I)V

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v2, "StringBuilder().apply(builderAction).toString()"

    invoke-static {v2, p1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {v1, p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1
.end method

.method public t(Lu0/D;Z)Z
    .locals 1

    iget-object v0, p0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, LA/A;

    iget-object v0, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, Lu0/q0;

    invoke-virtual {v0, p1}, Ljava/util/AbstractCollection;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz p2, :cond_0

    goto :goto_1

    :cond_0
    if-nez v0, :cond_2

    iget-object p2, p0, LA/A;->f:Ljava/lang/Object;

    check-cast p2, LA/A;

    iget-object p2, p2, LA/A;->e:Ljava/lang/Object;

    check-cast p2, Lu0/q0;

    invoke-virtual {p2, p1}, Ljava/util/AbstractCollection;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    goto :goto_1

    :cond_2
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    iget v0, p0, LA/A;->d:I

    sparse-switch v0, :sswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :sswitch_0
    iget-object v0, p0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, Lu0/q0;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :sswitch_1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Bounds{lower="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LA/A;->e:Ljava/lang/Object;

    check-cast v1, LX0/c;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " upper="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LA/A;->f:Ljava/lang/Object;

    check-cast v1, LX0/c;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    nop

    :sswitch_data_0
    .sparse-switch
        0xf -> :sswitch_1
        0x14 -> :sswitch_0
    .end sparse-switch
.end method

.method public u(I)Le1/d;
    .locals 34

    move/from16 v0, p1

    const/4 v1, 0x2

    const/4 v2, 0x4

    const/4 v5, 0x1

    move-object/from16 v6, p0

    iget-object v7, v6, LA/A;->f:Ljava/lang/Object;

    check-cast v7, Lv0/D;

    iget-object v8, v7, Lv0/D;->d:Lv0/t;

    invoke-virtual {v8}, Lv0/t;->getViewTreeOwners()Lv0/l;

    move-result-object v9

    if-eqz v9, :cond_0

    iget-object v9, v9, Lv0/l;->a:Landroidx/lifecycle/t;

    invoke-interface {v9}, Landroidx/lifecycle/t;->a()Landroidx/lifecycle/N;

    move-result-object v9

    if-eqz v9, :cond_0

    invoke-virtual {v9}, Landroidx/lifecycle/N;->f()Landroidx/lifecycle/o;

    move-result-object v9

    goto :goto_0

    :cond_0
    const/4 v9, 0x0

    :goto_0
    sget-object v10, Landroidx/lifecycle/o;->d:Landroidx/lifecycle/o;

    if-ne v9, v10, :cond_1

    :goto_1
    move v12, v0

    const/4 v3, 0x0

    goto/16 :goto_53

    :cond_1
    invoke-static {}, Landroid/view/accessibility/AccessibilityNodeInfo;->obtain()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v9

    new-instance v10, Le1/d;

    invoke-direct {v10, v9}, Le1/d;-><init>(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    iget-object v11, v10, Le1/d;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    invoke-virtual {v7}, Lv0/D;->l()Ll/s;

    move-result-object v12

    invoke-virtual {v12, v0}, Ll/s;->f(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lv0/H0;

    if-nez v12, :cond_2

    goto :goto_1

    :cond_2
    const/4 v13, -0x1

    iget-object v14, v12, Lv0/H0;->a:LB0/n;

    if-ne v0, v13, :cond_4

    invoke-virtual {v8}, Landroid/view/View;->getParentForAccessibility()Landroid/view/ViewParent;

    move-result-object v15

    instance-of v3, v15, Landroid/view/View;

    if-eqz v3, :cond_3

    move-object v3, v15

    check-cast v3, Landroid/view/View;

    goto :goto_2

    :cond_3
    const/4 v3, 0x0

    :goto_2
    iput v13, v10, Le1/d;->b:I

    invoke-virtual {v9, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->setParent(Landroid/view/View;)V

    goto :goto_4

    :cond_4
    invoke-virtual {v14}, LB0/n;->j()LB0/n;

    move-result-object v3

    if-eqz v3, :cond_5

    iget v3, v3, LB0/n;->g:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    goto :goto_3

    :cond_5
    const/4 v3, 0x0

    :goto_3
    if-eqz v3, :cond_b7

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    invoke-virtual {v8}, Lv0/t;->getSemanticsOwner()LB0/o;

    move-result-object v15

    invoke-virtual {v15}, LB0/o;->a()LB0/n;

    move-result-object v15

    iget v15, v15, LB0/n;->g:I

    if-ne v3, v15, :cond_6

    move v3, v13

    :cond_6
    iput v3, v10, Le1/d;->b:I

    invoke-virtual {v9, v8, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->setParent(Landroid/view/View;I)V

    :goto_4
    iput v0, v10, Le1/d;->c:I

    invoke-virtual {v9, v8, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setSource(Landroid/view/View;I)V

    invoke-virtual {v7, v12}, Lv0/D;->c(Lv0/H0;)Landroid/graphics/Rect;

    move-result-object v3

    invoke-virtual {v9, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->setBoundsInScreen(Landroid/graphics/Rect;)V

    const-string v3, "android.view.View"

    invoke-virtual {v10, v3}, Le1/d;->f(Ljava/lang/String;)V

    iget-object v3, v14, LB0/n;->d:LB0/i;

    sget-object v12, LB0/q;->w:LB0/t;

    iget-object v3, v3, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-interface {v3, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_7

    const-string v3, "android.widget.EditText"

    invoke-virtual {v10, v3}, Le1/d;->f(Ljava/lang/String;)V

    :cond_7
    sget-object v3, LB0/q;->t:LB0/t;

    iget-object v12, v14, LB0/n;->d:LB0/i;

    iget-object v15, v12, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-interface {v15, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8

    const-string v3, "android.widget.TextView"

    invoke-virtual {v10, v3}, Le1/d;->f(Ljava/lang/String;)V

    :cond_8
    sget-object v3, LB0/q;->r:LB0/t;

    invoke-virtual {v15, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_9

    const/4 v3, 0x0

    :cond_9
    check-cast v3, LB0/f;

    if-eqz v3, :cond_e

    iget-boolean v4, v14, LB0/n;->e:Z

    if-nez v4, :cond_a

    invoke-static {v14, v5, v2}, LB0/n;->h(LB0/n;ZI)Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_e

    :cond_a
    iget v4, v3, LB0/f;->a:I

    invoke-static {v4, v2}, LB0/f;->a(II)Z

    move-result v16

    const-string v13, "AccessibilityNodeInfo.roleDescription"

    if-eqz v16, :cond_b

    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    const v2, 0x7f0b0074

    invoke-virtual {v4, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v9}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    move-result-object v4

    invoke-virtual {v4, v13, v2}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    goto :goto_5

    :cond_b
    invoke-static {v4, v1}, LB0/f;->a(II)Z

    move-result v2

    if-eqz v2, :cond_c

    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v4, 0x7f0b0073

    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v9}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    move-result-object v4

    invoke-virtual {v4, v13, v2}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    goto :goto_5

    :cond_c
    invoke-static {v4}, Lv0/K;->v(I)Ljava/lang/String;

    move-result-object v2

    const/4 v13, 0x5

    invoke-static {v4, v13}, LB0/f;->a(II)Z

    move-result v4

    if-eqz v4, :cond_d

    invoke-virtual {v14}, LB0/n;->m()Z

    move-result v4

    if-nez v4, :cond_d

    iget-boolean v4, v12, LB0/i;->e:Z

    if-eqz v4, :cond_e

    :cond_d
    invoke-virtual {v10, v2}, Le1/d;->f(Ljava/lang/String;)V

    :cond_e
    :goto_5
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v9, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setPackageName(Ljava/lang/CharSequence;)V

    invoke-static {v14}, Lv0/K;->n(LB0/n;)Z

    move-result v2

    invoke-virtual {v9, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setImportantForAccessibility(Z)V

    const/4 v2, 0x4

    invoke-static {v14, v5, v2}, LB0/n;->h(LB0/n;ZI)Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v2

    const/4 v13, 0x0

    :goto_6
    if-ge v13, v2, :cond_12

    invoke-interface {v4, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v1, v17

    check-cast v1, LB0/n;

    invoke-virtual {v7}, Lv0/D;->l()Ll/s;

    move-result-object v5

    move/from16 v19, v2

    iget v2, v1, LB0/n;->g:I

    invoke-virtual {v5, v2}, Ll/s;->b(I)Z

    move-result v2

    if-eqz v2, :cond_f

    invoke-virtual {v8}, Lv0/t;->getAndroidViewsHandler$ui_release()Lv0/Z;

    move-result-object v2

    invoke-virtual {v2}, Lv0/Z;->getLayoutNodeToHolder()Ljava/util/HashMap;

    move-result-object v2

    iget-object v5, v1, LB0/n;->c:Lu0/D;

    invoke-virtual {v2, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_11

    iget v1, v1, LB0/n;->g:I

    const/4 v2, -0x1

    if-ne v1, v2, :cond_10

    :cond_f
    :goto_7
    const/4 v1, 0x1

    goto :goto_8

    :cond_10
    invoke-virtual {v9, v8, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->addChild(Landroid/view/View;I)V

    goto :goto_7

    :cond_11
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0

    :goto_8
    add-int/2addr v13, v1

    move v5, v1

    move/from16 v2, v19

    const/4 v1, 0x2

    goto :goto_6

    :cond_12
    move v1, v5

    iget v2, v7, Lv0/D;->n:I

    if-ne v0, v2, :cond_13

    invoke-virtual {v11, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setAccessibilityFocused(Z)V

    sget-object v1, Le1/b;->d:Le1/b;

    invoke-virtual {v10, v1}, Le1/d;->a(Le1/b;)V

    goto :goto_9

    :cond_13
    const/4 v1, 0x0

    invoke-virtual {v11, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setAccessibilityFocused(Z)V

    sget-object v1, Le1/b;->c:Le1/b;

    invoke-virtual {v10, v1}, Le1/d;->a(Le1/b;)V

    :goto_9
    invoke-static {v14}, Lv0/D;->o(LB0/n;)LD0/g;

    move-result-object v1

    if-eqz v1, :cond_30

    invoke-virtual {v8}, Lv0/t;->getFontFamilyResolver()LI0/k;

    invoke-virtual {v8}, Lv0/t;->getDensity()LP0/b;

    move-result-object v2

    new-instance v4, Landroid/text/SpannableString;

    iget-object v5, v1, LD0/g;->a:Ljava/lang/String;

    invoke-direct {v4, v5}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    iget-object v13, v1, LD0/g;->b:Ljava/util/List;

    if-eqz v13, :cond_1f

    invoke-interface {v13}, Ljava/util/List;->size()I

    move-result v6

    const/4 v0, 0x0

    :goto_a
    if-ge v0, v6, :cond_1f

    invoke-interface {v13, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v19

    move/from16 v25, v6

    move-object/from16 v6, v19

    check-cast v6, LD0/e;

    move-object/from16 v26, v13

    iget-object v13, v6, LD0/e;->a:Ljava/lang/Object;

    check-cast v13, LD0/B;

    move-object/from16 v27, v8

    iget-object v8, v13, LD0/B;->a:LO0/l;

    move-object/from16 v28, v10

    move-object/from16 v29, v11

    invoke-interface {v8}, LO0/l;->b()J

    move-result-wide v10

    iget-object v8, v13, LD0/B;->a:LO0/l;

    move-object/from16 v30, v14

    move-object/from16 v31, v15

    invoke-interface {v8}, LO0/l;->b()J

    move-result-wide v14

    invoke-static {v10, v11, v14, v15}, Lc0/u;->d(JJ)Z

    move-result v14

    const-wide/16 v32, 0x10

    if-eqz v14, :cond_14

    goto :goto_b

    :cond_14
    cmp-long v8, v10, v32

    if-eqz v8, :cond_15

    new-instance v8, LO0/c;

    invoke-direct {v8, v10, v11}, LO0/c;-><init>(J)V

    goto :goto_b

    :cond_15
    sget-object v8, LO0/j;->a:LO0/j;

    :goto_b
    invoke-interface {v8}, LO0/l;->b()J

    move-result-wide v10

    iget v8, v6, LD0/e;->b:I

    iget v6, v6, LD0/e;->c:I

    invoke-static {v4, v10, v11, v8, v6}, La/a;->x0(Landroid/text/Spannable;JII)V

    iget-wide v10, v13, LD0/B;->b:J

    move-object/from16 v19, v4

    move-wide/from16 v20, v10

    move-object/from16 v22, v2

    move/from16 v23, v8

    move/from16 v24, v6

    invoke-static/range {v19 .. v24}, La/a;->y0(Landroid/text/Spannable;JLP0/b;II)V

    iget-object v10, v13, LD0/B;->c:LI0/y;

    iget-object v11, v13, LD0/B;->d:LI0/s;

    if-nez v10, :cond_17

    if-eqz v11, :cond_16

    goto :goto_c

    :cond_16
    const/16 v10, 0x21

    goto :goto_e

    :cond_17
    :goto_c
    if-nez v10, :cond_18

    sget-object v10, LI0/y;->h:LI0/y;

    :cond_18
    if-eqz v11, :cond_19

    iget v11, v11, LI0/s;->a:I

    goto :goto_d

    :cond_19
    const/4 v11, 0x0

    :goto_d
    new-instance v14, Landroid/text/style/StyleSpan;

    invoke-static {v10, v11}, LG2/a;->v(LI0/y;I)I

    move-result v10

    invoke-direct {v14, v10}, Landroid/text/style/StyleSpan;-><init>(I)V

    const/16 v10, 0x21

    invoke-virtual {v4, v14, v8, v6, v10}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :goto_e
    iget-object v11, v13, LD0/B;->m:LO0/h;

    if-eqz v11, :cond_1b

    iget v11, v11, LO0/h;->a:I

    const/4 v14, 0x1

    or-int/lit8 v15, v11, 0x1

    if-ne v15, v11, :cond_1a

    new-instance v14, Landroid/text/style/UnderlineSpan;

    invoke-direct {v14}, Landroid/text/style/UnderlineSpan;-><init>()V

    invoke-virtual {v4, v14, v8, v6, v10}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :cond_1a
    const/4 v14, 0x2

    or-int/lit8 v15, v11, 0x2

    if-ne v15, v11, :cond_1b

    new-instance v11, Landroid/text/style/StrikethroughSpan;

    invoke-direct {v11}, Landroid/text/style/StrikethroughSpan;-><init>()V

    invoke-virtual {v4, v11, v8, v6, v10}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :cond_1b
    iget-object v11, v13, LD0/B;->j:LO0/m;

    if-eqz v11, :cond_1c

    new-instance v14, Landroid/text/style/ScaleXSpan;

    iget v11, v11, LO0/m;->a:F

    invoke-direct {v14, v11}, Landroid/text/style/ScaleXSpan;-><init>(F)V

    invoke-virtual {v4, v14, v8, v6, v10}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :cond_1c
    iget-object v11, v13, LD0/B;->k:LK0/b;

    if-eqz v11, :cond_1d

    sget-object v14, LM0/a;->a:LM0/a;

    invoke-virtual {v14, v11}, LM0/a;->a(LK0/b;)Ljava/lang/Object;

    move-result-object v11

    invoke-virtual {v4, v11, v8, v6, v10}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :cond_1d
    iget-wide v13, v13, LD0/B;->l:J

    cmp-long v11, v13, v32

    if-eqz v11, :cond_1e

    new-instance v11, Landroid/text/style/BackgroundColorSpan;

    invoke-static {v13, v14}, Lc0/p;->F(J)I

    move-result v13

    invoke-direct {v11, v13}, Landroid/text/style/BackgroundColorSpan;-><init>(I)V

    invoke-virtual {v4, v11, v8, v6, v10}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :cond_1e
    const/4 v6, 0x1

    add-int/2addr v0, v6

    move/from16 v6, v25

    move-object/from16 v13, v26

    move-object/from16 v8, v27

    move-object/from16 v10, v28

    move-object/from16 v11, v29

    move-object/from16 v14, v30

    move-object/from16 v15, v31

    goto/16 :goto_a

    :cond_1f
    move-object/from16 v27, v8

    move-object/from16 v28, v10

    move-object/from16 v29, v11

    move-object/from16 v30, v14

    move-object/from16 v31, v15

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v0

    sget-object v2, Lr2/t;->d:Lr2/t;

    iget-object v6, v1, LD0/g;->d:Ljava/util/List;

    if-eqz v6, :cond_23

    new-instance v8, Ljava/util/ArrayList;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v10

    invoke-direct {v8, v10}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v10

    const/4 v11, 0x0

    :goto_f
    if-ge v11, v10, :cond_22

    invoke-interface {v6, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    move-object v14, v13

    check-cast v14, LD0/e;

    iget-object v15, v14, LD0/e;->a:Ljava/lang/Object;

    instance-of v15, v15, LD0/L;

    if-eqz v15, :cond_21

    iget v15, v14, LD0/e;->b:I

    iget v14, v14, LD0/e;->c:I

    move-object/from16 v19, v2

    const/4 v2, 0x0

    invoke-static {v2, v0, v15, v14}, LD0/h;->c(IIII)Z

    move-result v14

    if-eqz v14, :cond_20

    invoke-virtual {v8, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_20
    :goto_10
    const/4 v2, 0x1

    goto :goto_11

    :cond_21
    move-object/from16 v19, v2

    goto :goto_10

    :goto_11
    add-int/2addr v11, v2

    move-object/from16 v2, v19

    goto :goto_f

    :cond_22
    move-object/from16 v19, v2

    goto :goto_12

    :cond_23
    move-object/from16 v19, v2

    move-object/from16 v8, v19

    :goto_12
    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v0

    const/4 v2, 0x0

    :goto_13
    if-ge v2, v0, :cond_25

    invoke-interface {v8, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LD0/e;

    iget-object v11, v10, LD0/e;->a:Ljava/lang/Object;

    check-cast v11, LD0/L;

    instance-of v13, v11, LD0/L;

    if-eqz v13, :cond_24

    new-instance v13, Landroid/text/style/TtsSpan$VerbatimBuilder;

    iget-object v11, v11, LD0/L;->a:Ljava/lang/String;

    invoke-direct {v13, v11}, Landroid/text/style/TtsSpan$VerbatimBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v13}, Landroid/text/style/TtsSpan$Builder;->build()Landroid/text/style/TtsSpan;

    move-result-object v11

    iget v13, v10, LD0/e;->b:I

    iget v10, v10, LD0/e;->c:I

    const/16 v14, 0x21

    invoke-virtual {v4, v11, v13, v10, v14}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    const/4 v10, 0x1

    add-int/2addr v2, v10

    goto :goto_13

    :cond_24
    new-instance v0, LB1/c;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0

    :cond_25
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v6, :cond_27

    new-instance v2, Ljava/util/ArrayList;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v8

    invoke-direct {v2, v8}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v8

    const/4 v10, 0x0

    :goto_14
    if-ge v10, v8, :cond_28

    invoke-interface {v6, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    move-object v13, v11

    check-cast v13, LD0/e;

    iget-object v14, v13, LD0/e;->a:Ljava/lang/Object;

    instance-of v14, v14, LD0/K;

    if-eqz v14, :cond_26

    iget v14, v13, LD0/e;->b:I

    iget v13, v13, LD0/e;->c:I

    const/4 v15, 0x0

    invoke-static {v15, v0, v14, v13}, LD0/h;->c(IIII)Z

    move-result v13

    if-eqz v13, :cond_26

    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_26
    const/4 v11, 0x1

    add-int/2addr v10, v11

    goto :goto_14

    :cond_27
    move-object/from16 v2, v19

    :cond_28
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v0

    const/4 v6, 0x0

    :goto_15
    iget-object v8, v7, Lv0/D;->G:LI0/h;

    if-ge v6, v0, :cond_2a

    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LD0/e;

    iget-object v11, v10, LD0/e;->a:Ljava/lang/Object;

    check-cast v11, LD0/K;

    iget-object v8, v8, LI0/h;->e:Ljava/lang/Object;

    check-cast v8, Ljava/util/WeakHashMap;

    invoke-virtual {v8, v11}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    if-nez v13, :cond_29

    new-instance v13, Landroid/text/style/URLSpan;

    iget-object v14, v11, LD0/K;->a:Ljava/lang/String;

    invoke-direct {v13, v14}, Landroid/text/style/URLSpan;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v11, v13}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_29
    check-cast v13, Landroid/text/style/URLSpan;

    iget v8, v10, LD0/e;->b:I

    iget v10, v10, LD0/e;->c:I

    const/16 v11, 0x21

    invoke-virtual {v4, v13, v8, v10, v11}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    const/4 v8, 0x1

    add-int/2addr v6, v8

    goto :goto_15

    :cond_2a
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v0

    invoke-virtual {v1, v0}, LD0/g;->a(I)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_16
    if-ge v2, v1, :cond_2f

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LD0/e;

    iget v6, v5, LD0/e;->b:I

    iget v10, v5, LD0/e;->c:I

    if-eq v6, v10, :cond_2e

    iget-object v11, v5, LD0/e;->a:Ljava/lang/Object;

    move-object v13, v11

    check-cast v13, LD0/l;

    instance-of v14, v13, LD0/k;

    if-eqz v14, :cond_2c

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v5, LD0/e;

    const-string v13, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url"

    invoke-static {v13, v11}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v11, LD0/k;

    invoke-direct {v5, v11, v6, v10}, LD0/e;-><init>(Ljava/lang/Object;II)V

    iget-object v13, v8, LI0/h;->f:Ljava/lang/Object;

    check-cast v13, Ljava/util/WeakHashMap;

    invoke-virtual {v13, v5}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    if-nez v14, :cond_2b

    new-instance v14, Landroid/text/style/URLSpan;

    iget-object v11, v11, LD0/k;->a:Ljava/lang/String;

    invoke-direct {v14, v11}, Landroid/text/style/URLSpan;-><init>(Ljava/lang/String;)V

    invoke-virtual {v13, v5, v14}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2b
    check-cast v14, Landroid/text/style/URLSpan;

    const/16 v5, 0x21

    invoke-virtual {v4, v14, v6, v10, v5}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :goto_17
    const/4 v6, 0x1

    goto :goto_18

    :cond_2c
    iget-object v11, v8, LI0/h;->g:Ljava/lang/Object;

    check-cast v11, Ljava/util/WeakHashMap;

    invoke-virtual {v11, v5}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    if-nez v14, :cond_2d

    new-instance v14, LL0/g;

    invoke-direct {v14, v13}, LL0/g;-><init>(LD0/l;)V

    invoke-virtual {v11, v5, v14}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2d
    check-cast v14, Landroid/text/style/ClickableSpan;

    const/16 v5, 0x21

    invoke-virtual {v4, v14, v6, v10, v5}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    goto :goto_17

    :cond_2e
    const/16 v5, 0x21

    goto :goto_17

    :goto_18
    add-int/2addr v2, v6

    goto :goto_16

    :cond_2f
    invoke-static {v4}, Lv0/D;->I(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    check-cast v0, Landroid/text/SpannableString;

    goto :goto_19

    :cond_30
    move-object/from16 v27, v8

    move-object/from16 v28, v10

    move-object/from16 v29, v11

    move-object/from16 v30, v14

    move-object/from16 v31, v15

    const/4 v0, 0x0

    :goto_19
    invoke-virtual {v9, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setText(Ljava/lang/CharSequence;)V

    sget-object v0, LB0/q;->C:LB0/t;

    move-object/from16 v1, v31

    invoke-interface {v1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_32

    const/4 v2, 0x1

    invoke-virtual {v9, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setContentInvalid(Z)V

    invoke-virtual {v1, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_31

    const/4 v0, 0x0

    :cond_31
    check-cast v0, Ljava/lang/CharSequence;

    invoke-virtual {v9, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setError(Ljava/lang/CharSequence;)V

    :cond_32
    move-object/from16 v0, v30

    invoke-virtual {v7, v0}, Lv0/D;->n(LB0/n;)Ljava/lang/String;

    move-result-object v2

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x1e

    if-lt v4, v5, :cond_33

    move-object/from16 v4, v29

    invoke-static {v4, v2}, LY0/a;->h(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/CharSequence;)V

    goto :goto_1a

    :cond_33
    move-object/from16 v4, v29

    invoke-virtual {v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    move-result-object v5

    const-string v6, "androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY"

    invoke-virtual {v5, v6, v2}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    :goto_1a
    invoke-static {v0}, Lv0/D;->m(LB0/n;)Z

    move-result v2

    invoke-virtual {v9, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCheckable(Z)V

    sget-object v2, LB0/q;->A:LB0/t;

    invoke-virtual {v1, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_34

    const/4 v2, 0x0

    :cond_34
    check-cast v2, LC0/a;

    if-eqz v2, :cond_36

    sget-object v5, LC0/a;->d:LC0/a;

    if-ne v2, v5, :cond_35

    const/4 v5, 0x1

    invoke-virtual {v4, v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

    goto :goto_1b

    :cond_35
    sget-object v5, LC0/a;->e:LC0/a;

    if-ne v2, v5, :cond_36

    const/4 v2, 0x0

    invoke-virtual {v4, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

    :cond_36
    :goto_1b
    sget-object v2, LB0/q;->z:LB0/t;

    invoke-virtual {v1, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_37

    const/4 v2, 0x0

    :cond_37
    check-cast v2, Ljava/lang/Boolean;

    if-eqz v2, :cond_3a

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v3, :cond_38

    const/4 v5, 0x0

    goto :goto_1c

    :cond_38
    iget v5, v3, LB0/f;->a:I

    const/4 v6, 0x4

    invoke-static {v5, v6}, LB0/f;->a(II)Z

    move-result v5

    :goto_1c
    if-eqz v5, :cond_39

    invoke-virtual {v9, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setSelected(Z)V

    goto :goto_1d

    :cond_39
    invoke-virtual {v4, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

    :cond_3a
    :goto_1d
    iget-boolean v2, v12, LB0/i;->e:Z

    if-eqz v2, :cond_3b

    const/4 v2, 0x1

    const/4 v5, 0x4

    invoke-static {v0, v2, v5}, LB0/n;->h(LB0/n;ZI)Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_3e

    :cond_3b
    sget-object v2, LB0/q;->a:LB0/t;

    invoke-virtual {v1, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_3c

    const/4 v2, 0x0

    :cond_3c
    check-cast v2, Ljava/util/List;

    if-eqz v2, :cond_3d

    invoke-static {v2}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    goto :goto_1e

    :cond_3d
    const/4 v2, 0x0

    :goto_1e
    invoke-virtual {v9, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setContentDescription(Ljava/lang/CharSequence;)V

    :cond_3e
    sget-object v2, LB0/q;->s:LB0/t;

    invoke-virtual {v1, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_3f

    const/4 v2, 0x0

    :cond_3f
    check-cast v2, Ljava/lang/String;

    if-eqz v2, :cond_42

    move-object v5, v0

    :goto_1f
    if-eqz v5, :cond_41

    sget-object v6, LB0/r;->a:LB0/t;

    iget-object v8, v5, LB0/n;->d:LB0/i;

    iget-object v10, v8, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-interface {v10, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_40

    invoke-virtual {v8, v6}, LB0/i;->a(LB0/t;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    goto :goto_20

    :cond_40
    invoke-virtual {v5}, LB0/n;->j()LB0/n;

    move-result-object v5

    goto :goto_1f

    :cond_41
    const/4 v5, 0x0

    :goto_20
    if-eqz v5, :cond_42

    invoke-virtual {v9, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setViewIdResourceName(Ljava/lang/String;)V

    :cond_42
    sget-object v2, LB0/q;->a:LB0/t;

    sget-object v2, LB0/q;->h:LB0/t;

    invoke-virtual {v1, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_43

    const/4 v2, 0x0

    :cond_43
    check-cast v2, Lq2/y;

    const-string v5, "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY"

    const/16 v6, 0x1c

    if-eqz v2, :cond_45

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v2, v6, :cond_44

    const/4 v2, 0x1

    invoke-static {v4, v2}, LE0/s;->C(Landroid/view/accessibility/AccessibilityNodeInfo;Z)V

    goto :goto_21

    :cond_44
    invoke-virtual {v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    move-result-object v2

    if-eqz v2, :cond_45

    const/4 v8, 0x0

    invoke-virtual {v2, v5, v8}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v10

    and-int/lit8 v8, v10, -0x3

    const/4 v10, 0x2

    or-int/2addr v8, v10

    invoke-virtual {v2, v5, v8}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    :cond_45
    :goto_21
    sget-object v2, LB0/q;->B:LB0/t;

    invoke-interface {v1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v9, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setPassword(Z)V

    sget-object v2, LB0/q;->E:LB0/t;

    invoke-interface {v1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v9, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setEditable(Z)V

    sget-object v2, LB0/q;->F:LB0/t;

    invoke-virtual {v1, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_46

    const/4 v2, 0x0

    :cond_46
    check-cast v2, Ljava/lang/Integer;

    if-eqz v2, :cond_47

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    goto :goto_22

    :cond_47
    const/4 v2, -0x1

    :goto_22
    invoke-virtual {v9, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setMaxTextLength(I)V

    invoke-static {v0}, Lv0/K;->f(LB0/n;)Z

    move-result v2

    invoke-virtual {v9, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setEnabled(Z)V

    sget-object v2, LB0/q;->k:LB0/t;

    invoke-interface {v1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v8

    invoke-virtual {v9, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->setFocusable(Z)V

    invoke-virtual {v9}, Landroid/view/accessibility/AccessibilityNodeInfo;->isFocusable()Z

    move-result v8

    if-eqz v8, :cond_49

    invoke-virtual {v12, v2}, LB0/i;->a(LB0/t;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    invoke-virtual {v9, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->setFocused(Z)V

    invoke-virtual {v9}, Landroid/view/accessibility/AccessibilityNodeInfo;->isFocused()Z

    move-result v8

    if-eqz v8, :cond_48

    const/4 v8, 0x2

    invoke-virtual {v4, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    goto :goto_23

    :cond_48
    const/4 v8, 0x1

    invoke-virtual {v4, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    :cond_49
    :goto_23
    invoke-static {v0}, Lv0/K;->q(LB0/n;)Z

    move-result v8

    invoke-virtual {v9, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->setVisibleToUser(Z)V

    sget-object v8, LB0/q;->j:LB0/t;

    invoke-virtual {v1, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    if-nez v8, :cond_4a

    const/4 v8, 0x0

    :cond_4a
    if-nez v8, :cond_b6

    const/4 v8, 0x0

    invoke-virtual {v4, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClickable(Z)V

    sget-object v8, LB0/h;->b:LB0/t;

    invoke-virtual {v1, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    if-nez v8, :cond_4b

    const/4 v8, 0x0

    :cond_4b
    check-cast v8, LB0/a;

    if-eqz v8, :cond_53

    sget-object v10, LB0/q;->z:LB0/t;

    invoke-virtual {v1, v10}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    if-nez v10, :cond_4c

    const/4 v10, 0x0

    :cond_4c
    sget-object v11, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v10, v11}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v3, :cond_4d

    const/4 v11, 0x0

    goto :goto_24

    :cond_4d
    iget v11, v3, LB0/f;->a:I

    const/4 v13, 0x4

    invoke-static {v11, v13}, LB0/f;->a(II)Z

    move-result v11

    :goto_24
    if-nez v11, :cond_50

    if-nez v3, :cond_4e

    const/4 v3, 0x0

    goto :goto_25

    :cond_4e
    iget v3, v3, LB0/f;->a:I

    const/4 v11, 0x3

    invoke-static {v3, v11}, LB0/f;->a(II)Z

    move-result v3

    :goto_25
    if-eqz v3, :cond_4f

    goto :goto_26

    :cond_4f
    const/4 v3, 0x0

    goto :goto_27

    :cond_50
    :goto_26
    const/4 v3, 0x1

    :goto_27
    if-eqz v3, :cond_52

    if-eqz v3, :cond_51

    if-nez v10, :cond_51

    goto :goto_28

    :cond_51
    const/4 v3, 0x0

    goto :goto_29

    :cond_52
    :goto_28
    const/4 v3, 0x1

    :goto_29
    invoke-virtual {v4, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClickable(Z)V

    invoke-static {v0}, Lv0/K;->f(LB0/n;)Z

    move-result v3

    if-eqz v3, :cond_53

    invoke-virtual {v9}, Landroid/view/accessibility/AccessibilityNodeInfo;->isClickable()Z

    move-result v3

    if-eqz v3, :cond_53

    new-instance v3, Le1/b;

    const/16 v10, 0x10

    iget-object v8, v8, LB0/a;->a:Ljava/lang/String;

    const/4 v11, 0x0

    invoke-direct {v3, v11, v10, v8, v11}, Le1/b;-><init>(Ljava/lang/Object;ILjava/lang/String;Ljava/lang/Class;)V

    move-object/from16 v8, v28

    invoke-virtual {v8, v3}, Le1/d;->a(Le1/b;)V

    :goto_2a
    const/4 v3, 0x0

    goto :goto_2b

    :cond_53
    move-object/from16 v8, v28

    goto :goto_2a

    :goto_2b
    invoke-virtual {v4, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->setLongClickable(Z)V

    sget-object v3, LB0/h;->c:LB0/t;

    invoke-virtual {v1, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_54

    const/4 v3, 0x0

    :cond_54
    check-cast v3, LB0/a;

    if-eqz v3, :cond_55

    const/4 v10, 0x1

    invoke-virtual {v4, v10}, Landroid/view/accessibility/AccessibilityNodeInfo;->setLongClickable(Z)V

    invoke-static {v0}, Lv0/K;->f(LB0/n;)Z

    move-result v10

    if-eqz v10, :cond_55

    new-instance v10, Le1/b;

    const/16 v11, 0x20

    iget-object v3, v3, LB0/a;->a:Ljava/lang/String;

    const/4 v13, 0x0

    invoke-direct {v10, v13, v11, v3, v13}, Le1/b;-><init>(Ljava/lang/Object;ILjava/lang/String;Ljava/lang/Class;)V

    invoke-virtual {v8, v10}, Le1/d;->a(Le1/b;)V

    :cond_55
    sget-object v3, LB0/h;->o:LB0/t;

    invoke-virtual {v1, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_56

    const/4 v3, 0x0

    :cond_56
    check-cast v3, LB0/a;

    if-eqz v3, :cond_57

    new-instance v10, Le1/b;

    const/16 v11, 0x4000

    iget-object v3, v3, LB0/a;->a:Ljava/lang/String;

    const/4 v13, 0x0

    invoke-direct {v10, v13, v11, v3, v13}, Le1/b;-><init>(Ljava/lang/Object;ILjava/lang/String;Ljava/lang/Class;)V

    invoke-virtual {v8, v10}, Le1/d;->a(Le1/b;)V

    :cond_57
    invoke-static {v0}, Lv0/K;->f(LB0/n;)Z

    move-result v3

    if-eqz v3, :cond_60

    sget-object v3, LB0/h;->i:LB0/t;

    invoke-virtual {v1, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_58

    const/4 v3, 0x0

    :cond_58
    check-cast v3, LB0/a;

    if-eqz v3, :cond_59

    new-instance v10, Le1/b;

    const/high16 v11, 0x200000

    iget-object v3, v3, LB0/a;->a:Ljava/lang/String;

    const/4 v13, 0x0

    invoke-direct {v10, v13, v11, v3, v13}, Le1/b;-><init>(Ljava/lang/Object;ILjava/lang/String;Ljava/lang/Class;)V

    invoke-virtual {v8, v10}, Le1/d;->a(Le1/b;)V

    :cond_59
    sget-object v3, LB0/h;->n:LB0/t;

    invoke-virtual {v1, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_5a

    const/4 v3, 0x0

    :cond_5a
    check-cast v3, LB0/a;

    if-eqz v3, :cond_5b

    new-instance v10, Le1/b;

    const v11, 0x1020054

    iget-object v3, v3, LB0/a;->a:Ljava/lang/String;

    const/4 v13, 0x0

    invoke-direct {v10, v13, v11, v3, v13}, Le1/b;-><init>(Ljava/lang/Object;ILjava/lang/String;Ljava/lang/Class;)V

    invoke-virtual {v8, v10}, Le1/d;->a(Le1/b;)V

    :cond_5b
    sget-object v3, LB0/h;->p:LB0/t;

    invoke-virtual {v1, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_5c

    const/4 v3, 0x0

    :cond_5c
    check-cast v3, LB0/a;

    if-eqz v3, :cond_5d

    new-instance v10, Le1/b;

    const/high16 v11, 0x10000

    iget-object v3, v3, LB0/a;->a:Ljava/lang/String;

    const/4 v13, 0x0

    invoke-direct {v10, v13, v11, v3, v13}, Le1/b;-><init>(Ljava/lang/Object;ILjava/lang/String;Ljava/lang/Class;)V

    invoke-virtual {v8, v10}, Le1/d;->a(Le1/b;)V

    :cond_5d
    sget-object v3, LB0/h;->q:LB0/t;

    invoke-virtual {v1, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_5e

    const/4 v3, 0x0

    :cond_5e
    check-cast v3, LB0/a;

    if-eqz v3, :cond_60

    invoke-virtual {v9}, Landroid/view/accessibility/AccessibilityNodeInfo;->isFocused()Z

    move-result v10

    if-eqz v10, :cond_60

    invoke-virtual/range {v27 .. v27}, Lv0/t;->getClipboardManager()Lv0/h;

    move-result-object v10

    iget-object v10, v10, Lv0/h;->a:Landroid/content/ClipboardManager;

    invoke-virtual {v10}, Landroid/content/ClipboardManager;->getPrimaryClipDescription()Landroid/content/ClipDescription;

    move-result-object v10

    if-eqz v10, :cond_5f

    const-string v11, "text/*"

    invoke-virtual {v10, v11}, Landroid/content/ClipDescription;->hasMimeType(Ljava/lang/String;)Z

    move-result v10

    goto :goto_2c

    :cond_5f
    const/4 v10, 0x0

    :goto_2c
    if-eqz v10, :cond_60

    new-instance v10, Le1/b;

    const v11, 0x8000

    iget-object v3, v3, LB0/a;->a:Ljava/lang/String;

    const/4 v13, 0x0

    invoke-direct {v10, v13, v11, v3, v13}, Le1/b;-><init>(Ljava/lang/Object;ILjava/lang/String;Ljava/lang/Class;)V

    invoke-virtual {v8, v10}, Le1/d;->a(Le1/b;)V

    :cond_60
    invoke-static {v0}, Lv0/D;->p(LB0/n;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_62

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_61

    goto :goto_2d

    :cond_61
    const/4 v3, 0x0

    goto :goto_2e

    :cond_62
    :goto_2d
    const/4 v3, 0x1

    :goto_2e
    if-nez v3, :cond_6f

    invoke-virtual {v7, v0}, Lv0/D;->k(LB0/n;)I

    move-result v3

    invoke-virtual {v7, v0}, Lv0/D;->j(LB0/n;)I

    move-result v10

    invoke-virtual {v9, v3, v10}, Landroid/view/accessibility/AccessibilityNodeInfo;->setTextSelection(II)V

    sget-object v3, LB0/h;->h:LB0/t;

    invoke-virtual {v1, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_63

    const/4 v3, 0x0

    :cond_63
    check-cast v3, LB0/a;

    new-instance v10, Le1/b;

    if-eqz v3, :cond_64

    iget-object v3, v3, LB0/a;->a:Ljava/lang/String;

    goto :goto_2f

    :cond_64
    const/4 v3, 0x0

    :goto_2f
    const/high16 v11, 0x20000

    const/4 v13, 0x0

    invoke-direct {v10, v13, v11, v3, v13}, Le1/b;-><init>(Ljava/lang/Object;ILjava/lang/String;Ljava/lang/Class;)V

    invoke-virtual {v8, v10}, Le1/d;->a(Le1/b;)V

    const/16 v3, 0x100

    invoke-virtual {v4, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    const/16 v3, 0x200

    invoke-virtual {v4, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    const/16 v3, 0xb

    invoke-virtual {v4, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->setMovementGranularities(I)V

    sget-object v3, LB0/q;->a:LB0/t;

    invoke-virtual {v1, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_65

    const/4 v3, 0x0

    :cond_65
    check-cast v3, Ljava/util/List;

    if-eqz v3, :cond_67

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_66

    goto :goto_30

    :cond_66
    const/4 v3, 0x0

    goto :goto_31

    :cond_67
    :goto_30
    const/4 v3, 0x1

    :goto_31
    if-eqz v3, :cond_6f

    sget-object v3, LB0/h;->a:LB0/t;

    invoke-interface {v1, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6f

    sget-object v3, LB0/q;->w:LB0/t;

    iget-object v10, v12, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-interface {v10, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_69

    iget-object v3, v12, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {v3, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_68

    const/4 v2, 0x0

    :cond_68
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_69

    :goto_32
    const/4 v2, 0x1

    goto :goto_36

    :cond_69
    sget-object v2, Lv0/m;->i:Lv0/m;

    iget-object v3, v0, LB0/n;->c:Lu0/D;

    invoke-virtual {v3}, Lu0/D;->s()Lu0/D;

    move-result-object v3

    :goto_33
    if-eqz v3, :cond_6b

    invoke-virtual {v2, v3}, Lv0/m;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Boolean;

    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    if-eqz v10, :cond_6a

    goto :goto_34

    :cond_6a
    invoke-virtual {v3}, Lu0/D;->s()Lu0/D;

    move-result-object v3

    goto :goto_33

    :cond_6b
    const/4 v3, 0x0

    :goto_34
    if-eqz v3, :cond_6e

    invoke-virtual {v3}, Lu0/D;->o()LB0/i;

    move-result-object v2

    if-eqz v2, :cond_6d

    sget-object v3, LB0/q;->k:LB0/t;

    iget-object v2, v2, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {v2, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_6c

    const/4 v2, 0x0

    :cond_6c
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v2, v3}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    goto :goto_35

    :cond_6d
    const/4 v2, 0x0

    :goto_35
    if-nez v2, :cond_6e

    goto :goto_32

    :cond_6e
    const/4 v2, 0x0

    :goto_36
    if-nez v2, :cond_6f

    invoke-virtual {v9}, Landroid/view/accessibility/AccessibilityNodeInfo;->getMovementGranularities()I

    move-result v2

    or-int/lit8 v2, v2, 0x14

    invoke-virtual {v4, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setMovementGranularities(I)V

    :cond_6f
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    const-string v10, "androidx.compose.ui.semantics.id"

    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v8}, Le1/d;->e()Ljava/lang/CharSequence;

    move-result-object v10

    if-eqz v10, :cond_71

    invoke-interface {v10}, Ljava/lang/CharSequence;->length()I

    move-result v10

    if-nez v10, :cond_70

    goto :goto_37

    :cond_70
    const/4 v10, 0x0

    goto :goto_38

    :cond_71
    :goto_37
    const/4 v10, 0x1

    :goto_38
    if-nez v10, :cond_72

    sget-object v10, LB0/h;->a:LB0/t;

    invoke-interface {v1, v10}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_72

    const-string v10, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY"

    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_72
    sget-object v10, LB0/q;->s:LB0/t;

    invoke-interface {v1, v10}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_73

    const-string v10, "androidx.compose.ui.semantics.testTag"

    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_73
    invoke-virtual {v9, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->setAvailableExtraData(Ljava/util/List;)V

    sget-object v3, LB0/q;->c:LB0/t;

    invoke-virtual {v1, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_74

    const/4 v3, 0x0

    :cond_74
    check-cast v3, LB0/e;

    const/4 v9, 0x0

    if-eqz v3, :cond_78

    sget-object v10, LB0/h;->g:LB0/t;

    invoke-interface {v1, v10}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_75

    const-string v1, "android.widget.SeekBar"

    invoke-virtual {v8, v1}, Le1/d;->f(Ljava/lang/String;)V

    goto :goto_39

    :cond_75
    const-string v1, "android.widget.ProgressBar"

    invoke-virtual {v8, v1}, Le1/d;->f(Ljava/lang/String;)V

    :goto_39
    sget-object v1, LB0/e;->c:LB0/e;

    iget-object v11, v3, LB0/e;->a:LK2/a;

    if-eq v3, v1, :cond_76

    iget v1, v11, LK2/a;->a:F

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    iget v3, v11, LK2/a;->b:F

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    const/4 v13, 0x1

    invoke-static {v13, v1, v3, v9}, Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;->obtain(IFFF)Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;

    move-result-object v1

    invoke-virtual {v4, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setRangeInfo(Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;)V

    :cond_76
    iget-object v1, v12, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-interface {v1, v10}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_78

    invoke-static {v0}, Lv0/K;->f(LB0/n;)Z

    move-result v1

    if-eqz v1, :cond_78

    iget v1, v11, LK2/a;->b:F

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    iget v3, v11, LK2/a;->a:F

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    invoke-static {v1, v3}, LE1/b;->y(FF)F

    move-result v1

    cmpg-float v1, v9, v1

    if-gez v1, :cond_77

    sget-object v1, Le1/b;->e:Le1/b;

    invoke-virtual {v8, v1}, Le1/d;->a(Le1/b;)V

    :cond_77
    iget v1, v11, LK2/a;->a:F

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    iget v3, v11, LK2/a;->b:F

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    invoke-static {v1, v3}, LE1/b;->z(FF)F

    move-result v1

    cmpl-float v1, v9, v1

    if-lez v1, :cond_78

    sget-object v1, Le1/b;->f:Le1/b;

    invoke-virtual {v8, v1}, Le1/d;->a(Le1/b;)V

    :cond_78
    invoke-static {v8, v0}, Lv0/x;->a(Le1/d;LB0/n;)V

    invoke-virtual {v0}, LB0/n;->i()LB0/i;

    move-result-object v1

    sget-object v3, LB0/q;->f:LB0/t;

    iget-object v1, v1, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {v1, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_79

    const/4 v1, 0x0

    :cond_79
    check-cast v1, LB0/b;

    if-eqz v1, :cond_7a

    iget v3, v1, LB0/b;->a:I

    iget v1, v1, LB0/b;->b:I

    const/4 v10, 0x0

    invoke-static {v3, v1, v10, v10}, Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;->obtain(IIZI)Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;

    move-result-object v1

    invoke-virtual {v4, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCollectionInfo(Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;)V

    goto :goto_3e

    :cond_7a
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0}, LB0/n;->i()LB0/i;

    move-result-object v3

    sget-object v10, LB0/q;->e:LB0/t;

    iget-object v3, v3, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {v3, v10}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_7b

    const/4 v3, 0x0

    :cond_7b
    if-eqz v3, :cond_7d

    const/4 v3, 0x1

    const/4 v10, 0x4

    invoke-static {v0, v3, v10}, LB0/n;->h(LB0/n;ZI)Ljava/util/List;

    move-result-object v11

    invoke-interface {v11}, Ljava/util/List;->size()I

    move-result v3

    const/4 v10, 0x0

    :goto_3a
    if-ge v10, v3, :cond_7d

    invoke-interface {v11, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LB0/n;

    invoke-virtual {v13}, LB0/n;->i()LB0/i;

    move-result-object v14

    sget-object v15, LB0/q;->z:LB0/t;

    iget-object v14, v14, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-interface {v14, v15}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_7c

    invoke-virtual {v1, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_7c
    const/4 v13, 0x1

    add-int/2addr v10, v13

    goto :goto_3a

    :cond_7d
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_80

    invoke-static {v1}, Lr2/x;->f(Ljava/util/ArrayList;)Z

    move-result v3

    if-eqz v3, :cond_7e

    const/4 v10, 0x1

    goto :goto_3b

    :cond_7e
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v10

    :goto_3b
    if-eqz v3, :cond_7f

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    :goto_3c
    const/4 v3, 0x0

    goto :goto_3d

    :cond_7f
    const/4 v1, 0x1

    goto :goto_3c

    :goto_3d
    invoke-static {v10, v1, v3, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;->obtain(IIZI)Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;

    move-result-object v1

    invoke-virtual {v4, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCollectionInfo(Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;)V

    :cond_80
    :goto_3e
    invoke-virtual {v0}, LB0/n;->i()LB0/i;

    move-result-object v1

    sget-object v3, LB0/q;->g:LB0/t;

    iget-object v1, v1, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {v1, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_81

    const/4 v1, 0x0

    :cond_81
    if-nez v1, :cond_b5

    invoke-virtual {v0}, LB0/n;->j()LB0/n;

    move-result-object v1

    if-nez v1, :cond_82

    goto/16 :goto_43

    :cond_82
    invoke-virtual {v1}, LB0/n;->i()LB0/i;

    move-result-object v3

    sget-object v10, LB0/q;->e:LB0/t;

    iget-object v3, v3, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {v3, v10}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_83

    const/4 v3, 0x0

    :cond_83
    if-eqz v3, :cond_8c

    invoke-virtual {v1}, LB0/n;->i()LB0/i;

    move-result-object v3

    sget-object v10, LB0/q;->f:LB0/t;

    iget-object v3, v3, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {v3, v10}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_84

    const/4 v3, 0x0

    :cond_84
    check-cast v3, LB0/b;

    if-eqz v3, :cond_85

    iget v10, v3, LB0/b;->a:I

    if-ltz v10, :cond_8c

    iget v3, v3, LB0/b;->b:I

    if-gez v3, :cond_85

    goto/16 :goto_43

    :cond_85
    invoke-virtual {v0}, LB0/n;->i()LB0/i;

    move-result-object v3

    sget-object v10, LB0/q;->z:LB0/t;

    iget-object v3, v3, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-interface {v3, v10}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_86

    goto/16 :goto_43

    :cond_86
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    const/4 v10, 0x1

    const/4 v11, 0x4

    invoke-static {v1, v10, v11}, LB0/n;->h(LB0/n;ZI)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v10

    const/4 v11, 0x0

    const/4 v13, 0x0

    :goto_3f
    if-ge v11, v10, :cond_88

    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LB0/n;

    invoke-virtual {v14}, LB0/n;->i()LB0/i;

    move-result-object v15

    sget-object v6, LB0/q;->z:LB0/t;

    iget-object v15, v15, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-interface {v15, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_87

    invoke-virtual {v3, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v6, v14, LB0/n;->c:Lu0/D;

    invoke-virtual {v6}, Lu0/D;->t()I

    move-result v6

    iget-object v14, v0, LB0/n;->c:Lu0/D;

    invoke-virtual {v14}, Lu0/D;->t()I

    move-result v14

    if-ge v6, v14, :cond_87

    const/4 v6, 0x1

    add-int/2addr v13, v6

    goto :goto_40

    :cond_87
    const/4 v6, 0x1

    :goto_40
    add-int/2addr v11, v6

    const/16 v6, 0x1c

    goto :goto_3f

    :cond_88
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_8c

    invoke-static {v3}, Lr2/x;->f(Ljava/util/ArrayList;)Z

    move-result v1

    if-eqz v1, :cond_89

    const/16 v18, 0x0

    goto :goto_41

    :cond_89
    move/from16 v18, v13

    :goto_41
    if-eqz v1, :cond_8a

    move/from16 v20, v13

    goto :goto_42

    :cond_8a
    const/16 v20, 0x0

    :goto_42
    invoke-virtual {v0}, LB0/n;->i()LB0/i;

    move-result-object v1

    sget-object v3, LB0/q;->z:LB0/t;

    iget-object v1, v1, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {v1, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_8b

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    :cond_8b
    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v23

    const/16 v21, 0x1

    const/16 v22, 0x0

    const/16 v19, 0x1

    invoke-static/range {v18 .. v23}, Landroid/view/accessibility/AccessibilityNodeInfo$CollectionItemInfo;->obtain(IIIIZZ)Landroid/view/accessibility/AccessibilityNodeInfo$CollectionItemInfo;

    move-result-object v1

    invoke-virtual {v4, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCollectionItemInfo(Landroid/view/accessibility/AccessibilityNodeInfo$CollectionItemInfo;)V

    :cond_8c
    :goto_43
    sget-object v1, LB0/q;->o:LB0/t;

    iget-object v3, v12, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {v3, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_8d

    const/4 v1, 0x0

    :cond_8d
    check-cast v1, LB0/g;

    sget-object v3, LB0/h;->d:LB0/t;

    iget-object v6, v12, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {v6, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_8e

    const/4 v3, 0x0

    :cond_8e
    check-cast v3, LB0/a;

    if-eqz v1, :cond_98

    if-eqz v3, :cond_98

    invoke-virtual {v0}, LB0/n;->i()LB0/i;

    move-result-object v6

    sget-object v10, LB0/q;->f:LB0/t;

    iget-object v6, v6, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {v6, v10}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-nez v6, :cond_8f

    const/4 v6, 0x0

    :cond_8f
    if-nez v6, :cond_92

    invoke-virtual {v0}, LB0/n;->i()LB0/i;

    move-result-object v6

    sget-object v10, LB0/q;->e:LB0/t;

    iget-object v6, v6, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {v6, v10}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-nez v6, :cond_90

    const/4 v6, 0x0

    :cond_90
    if-eqz v6, :cond_91

    goto :goto_44

    :cond_91
    const/4 v6, 0x0

    goto :goto_45

    :cond_92
    :goto_44
    const/4 v6, 0x1

    :goto_45
    if-nez v6, :cond_93

    const-string v6, "android.widget.HorizontalScrollView"

    invoke-virtual {v8, v6}, Le1/d;->f(Ljava/lang/String;)V

    :cond_93
    invoke-virtual {v1}, LB0/g;->a()LD2/a;

    move-result-object v6

    invoke-interface {v6}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    move-result v6

    cmpl-float v6, v6, v9

    if-lez v6, :cond_94

    const/4 v6, 0x1

    invoke-virtual {v4, v6}, Landroid/view/accessibility/AccessibilityNodeInfo;->setScrollable(Z)V

    :cond_94
    invoke-static {v0}, Lv0/K;->f(LB0/n;)Z

    move-result v6

    if-eqz v6, :cond_98

    invoke-static {v1}, Lv0/D;->v(LB0/g;)Z

    move-result v6

    if-eqz v6, :cond_96

    sget-object v6, Le1/b;->e:Le1/b;

    invoke-virtual {v8, v6}, Le1/d;->a(Le1/b;)V

    invoke-static {v0}, Lv0/K;->g(LB0/n;)Z

    move-result v6

    if-nez v6, :cond_95

    sget-object v6, Le1/b;->j:Le1/b;

    goto :goto_46

    :cond_95
    sget-object v6, Le1/b;->h:Le1/b;

    :goto_46
    invoke-virtual {v8, v6}, Le1/d;->a(Le1/b;)V

    :cond_96
    invoke-static {v1}, Lv0/D;->u(LB0/g;)Z

    move-result v1

    if-eqz v1, :cond_98

    sget-object v1, Le1/b;->f:Le1/b;

    invoke-virtual {v8, v1}, Le1/d;->a(Le1/b;)V

    invoke-static {v0}, Lv0/K;->g(LB0/n;)Z

    move-result v1

    if-nez v1, :cond_97

    sget-object v1, Le1/b;->h:Le1/b;

    goto :goto_47

    :cond_97
    sget-object v1, Le1/b;->j:Le1/b;

    :goto_47
    invoke-virtual {v8, v1}, Le1/d;->a(Le1/b;)V

    :cond_98
    invoke-virtual {v0}, LB0/n;->k()LB0/i;

    move-result-object v1

    sget-object v6, LB0/q;->p:LB0/t;

    invoke-static {v1, v6}, LE1/b;->O(LB0/i;LB0/t;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LB0/g;

    if-eqz v1, :cond_a0

    if-eqz v3, :cond_a0

    invoke-virtual {v0}, LB0/n;->i()LB0/i;

    move-result-object v3

    sget-object v6, LB0/q;->f:LB0/t;

    iget-object v3, v3, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {v3, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_99

    const/4 v3, 0x0

    :cond_99
    if-nez v3, :cond_9c

    invoke-virtual {v0}, LB0/n;->i()LB0/i;

    move-result-object v3

    sget-object v6, LB0/q;->e:LB0/t;

    iget-object v3, v3, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-virtual {v3, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_9a

    const/4 v3, 0x0

    :cond_9a
    if-eqz v3, :cond_9b

    goto :goto_48

    :cond_9b
    const/4 v3, 0x0

    goto :goto_49

    :cond_9c
    :goto_48
    const/4 v3, 0x1

    :goto_49
    if-nez v3, :cond_9d

    const-string v3, "android.widget.ScrollView"

    invoke-virtual {v8, v3}, Le1/d;->f(Ljava/lang/String;)V

    :cond_9d
    invoke-virtual {v1}, LB0/g;->a()LD2/a;

    move-result-object v3

    invoke-interface {v3}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    cmpl-float v3, v3, v9

    if-lez v3, :cond_9e

    const/4 v3, 0x1

    invoke-virtual {v4, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->setScrollable(Z)V

    :cond_9e
    invoke-static {v0}, Lv0/K;->f(LB0/n;)Z

    move-result v3

    if-eqz v3, :cond_a0

    invoke-static {v1}, Lv0/D;->v(LB0/g;)Z

    move-result v3

    if-eqz v3, :cond_9f

    sget-object v3, Le1/b;->e:Le1/b;

    invoke-virtual {v8, v3}, Le1/d;->a(Le1/b;)V

    sget-object v3, Le1/b;->i:Le1/b;

    invoke-virtual {v8, v3}, Le1/d;->a(Le1/b;)V

    :cond_9f
    invoke-static {v1}, Lv0/D;->u(LB0/g;)Z

    move-result v1

    if-eqz v1, :cond_a0

    sget-object v1, Le1/b;->f:Le1/b;

    invoke-virtual {v8, v1}, Le1/d;->a(Le1/b;)V

    sget-object v1, Le1/b;->g:Le1/b;

    invoke-virtual {v8, v1}, Le1/d;->a(Le1/b;)V

    :cond_a0
    const/16 v1, 0x1d

    if-lt v2, v1, :cond_a1

    invoke-static {v8, v0}, Lv0/y;->a(Le1/d;LB0/n;)V

    :cond_a1
    invoke-virtual {v0}, LB0/n;->k()LB0/i;

    move-result-object v1

    sget-object v3, LB0/q;->d:LB0/t;

    invoke-static {v1, v3}, LE1/b;->O(LB0/i;LB0/t;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    const/16 v3, 0x1c

    if-lt v2, v3, :cond_a2

    invoke-static {v4, v1}, LE0/s;->v(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/CharSequence;)V

    goto :goto_4a

    :cond_a2
    invoke-virtual {v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    move-result-object v2

    const-string v3, "androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY"

    invoke-virtual {v2, v3, v1}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    :goto_4a
    invoke-static {v0}, Lv0/K;->f(LB0/n;)Z

    move-result v1

    if-eqz v1, :cond_ad

    invoke-virtual {v0}, LB0/n;->k()LB0/i;

    move-result-object v1

    sget-object v2, LB0/h;->r:LB0/t;

    invoke-static {v1, v2}, LE1/b;->O(LB0/i;LB0/t;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LB0/a;

    if-eqz v1, :cond_a3

    new-instance v2, Le1/b;

    const/high16 v3, 0x40000

    iget-object v1, v1, LB0/a;->a:Ljava/lang/String;

    invoke-direct {v2, v3, v1}, Le1/b;-><init>(ILjava/lang/String;)V

    invoke-virtual {v8, v2}, Le1/d;->a(Le1/b;)V

    :cond_a3
    invoke-virtual {v0}, LB0/n;->k()LB0/i;

    move-result-object v1

    sget-object v2, LB0/h;->s:LB0/t;

    invoke-static {v1, v2}, LE1/b;->O(LB0/i;LB0/t;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LB0/a;

    if-eqz v1, :cond_a4

    new-instance v2, Le1/b;

    const/high16 v3, 0x80000

    iget-object v1, v1, LB0/a;->a:Ljava/lang/String;

    invoke-direct {v2, v3, v1}, Le1/b;-><init>(ILjava/lang/String;)V

    invoke-virtual {v8, v2}, Le1/d;->a(Le1/b;)V

    :cond_a4
    invoke-virtual {v0}, LB0/n;->k()LB0/i;

    move-result-object v1

    sget-object v2, LB0/h;->t:LB0/t;

    invoke-static {v1, v2}, LE1/b;->O(LB0/i;LB0/t;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LB0/a;

    if-eqz v1, :cond_a5

    new-instance v2, Le1/b;

    const/high16 v3, 0x100000

    iget-object v1, v1, LB0/a;->a:Ljava/lang/String;

    invoke-direct {v2, v3, v1}, Le1/b;-><init>(ILjava/lang/String;)V

    invoke-virtual {v8, v2}, Le1/d;->a(Le1/b;)V

    :cond_a5
    invoke-virtual {v0}, LB0/n;->k()LB0/i;

    move-result-object v1

    sget-object v2, LB0/h;->v:LB0/t;

    iget-object v1, v1, LB0/i;->d:Ljava/util/LinkedHashMap;

    invoke-interface {v1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_ad

    invoke-virtual {v0}, LB0/n;->k()LB0/i;

    move-result-object v1

    invoke-virtual {v1, v2}, LB0/i;->a(LB0/t;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    sget-object v3, Lv0/D;->N:Ll/r;

    iget v6, v3, Ll/r;->b:I

    if-ge v2, v6, :cond_ac

    new-instance v2, Ll/I;

    const/4 v6, 0x0

    invoke-direct {v2, v6}, Ll/I;-><init>(I)V

    sget-object v6, Ll/E;->a:Ll/x;

    new-instance v6, Ll/x;

    invoke-direct {v6}, Ll/x;-><init>()V

    iget-object v9, v7, Lv0/D;->t:Ll/I;

    iget-object v10, v9, Ll/I;->d:[I

    iget v11, v9, Ll/I;->f:I

    move/from16 v12, p1

    invoke-static {v11, v12, v10}, Lm/a;->a(II[I)I

    move-result v10

    if-ltz v10, :cond_a6

    const/4 v10, 0x1

    goto :goto_4b

    :cond_a6
    const/4 v10, 0x0

    :goto_4b
    if-eqz v10, :cond_aa

    invoke-virtual {v9, v12}, Ll/I;->b(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ll/x;

    new-instance v11, Ll/r;

    invoke-direct {v11}, Ll/r;-><init>()V

    iget-object v13, v3, Ll/r;->a:[I

    iget v3, v3, Ll/r;->b:I

    const/4 v14, 0x0

    :goto_4c
    if-ge v14, v3, :cond_a7

    aget v15, v13, v14

    invoke-virtual {v11, v15}, Ll/r;->a(I)V

    const/4 v15, 0x1

    add-int/2addr v14, v15

    goto :goto_4c

    :cond_a7
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v13

    if-gtz v13, :cond_a9

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-gtz v1, :cond_a8

    goto :goto_4d

    :cond_a8
    const/4 v13, 0x0

    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lm0/a;->k(Ljava/lang/Object;)V

    invoke-virtual {v11, v13}, Ll/r;->c(I)I

    const/4 v0, 0x0

    throw v0

    :cond_a9
    const/4 v0, 0x0

    const/4 v13, 0x0

    invoke-interface {v1, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lm0/a;->k(Ljava/lang/Object;)V

    invoke-static {v10}, LE2/l;->b(Ljava/lang/Object;)V

    throw v0

    :cond_aa
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v10

    if-gtz v10, :cond_ab

    :goto_4d
    iget-object v1, v7, Lv0/D;->s:Ll/I;

    invoke-virtual {v1, v12, v2}, Ll/I;->c(ILjava/lang/Object;)V

    invoke-virtual {v9, v12, v6}, Ll/I;->c(ILjava/lang/Object;)V

    goto :goto_4e

    :cond_ab
    const/4 v2, 0x0

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lm0/a;->k(Ljava/lang/Object;)V

    invoke-virtual {v3, v2}, Ll/r;->c(I)I

    const/4 v0, 0x0

    throw v0

    :cond_ac
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Can\'t have more than "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, v3, Ll/r;->b:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " custom actions for one widget"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_ad
    move/from16 v12, p1

    :goto_4e
    invoke-virtual {v7, v0}, Lv0/D;->r(LB0/n;)Z

    move-result v0

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1c

    if-lt v1, v2, :cond_ae

    invoke-static {v4, v0}, LE0/s;->w(Landroid/view/accessibility/AccessibilityNodeInfo;Z)V

    goto :goto_4f

    :cond_ae
    invoke-virtual {v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    move-result-object v1

    if-eqz v1, :cond_af

    const/4 v2, 0x0

    invoke-virtual {v1, v5, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v2

    and-int/lit8 v2, v2, -0x2

    or-int/2addr v0, v2

    invoke-virtual {v1, v5, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    :cond_af
    :goto_4f
    iget-object v0, v7, Lv0/D;->C:Ll/q;

    invoke-virtual {v0, v12}, Ll/q;->c(I)I

    move-result v1

    if-ltz v1, :cond_b0

    iget-object v0, v0, Ll/q;->c:[I

    aget v0, v0, v1

    move v2, v0

    const/4 v0, -0x1

    goto :goto_50

    :cond_b0
    const/4 v0, -0x1

    const/4 v2, -0x1

    :goto_50
    if-eq v2, v0, :cond_b1

    invoke-virtual/range {v27 .. v27}, Lv0/t;->getAndroidViewsHandler$ui_release()Lv0/Z;

    move-result-object v0

    invoke-static {v0, v2}, Lv0/K;->t(Lv0/Z;I)V

    move-object/from16 v0, v27

    invoke-virtual {v4, v0, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setTraversalBefore(Landroid/view/View;I)V

    iget-object v1, v7, Lv0/D;->E:Ljava/lang/String;

    const/4 v2, 0x0

    invoke-virtual {v7, v12, v8, v1, v2}, Lv0/D;->b(ILe1/d;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_51

    :cond_b1
    move-object/from16 v0, v27

    :goto_51
    iget-object v1, v7, Lv0/D;->D:Ll/q;

    invoke-virtual {v1, v12}, Ll/q;->c(I)I

    move-result v2

    if-ltz v2, :cond_b2

    iget-object v1, v1, Ll/q;->c:[I

    aget v2, v1, v2

    const/4 v1, -0x1

    goto :goto_52

    :cond_b2
    const/4 v1, -0x1

    const/4 v2, -0x1

    :goto_52
    if-eq v2, v1, :cond_b3

    invoke-virtual {v0}, Lv0/t;->getAndroidViewsHandler$ui_release()Lv0/Z;

    move-result-object v0

    invoke-static {v0, v2}, Lv0/K;->t(Lv0/Z;I)V

    :cond_b3
    move-object v3, v8

    :goto_53
    iget-boolean v0, v7, Lv0/D;->p:Z

    if-eqz v0, :cond_b4

    iget v0, v7, Lv0/D;->n:I

    if-ne v12, v0, :cond_b4

    iput-object v3, v7, Lv0/D;->o:Le1/d;

    :cond_b4
    return-object v3

    :cond_b5
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0

    :cond_b6
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0

    :cond_b7
    move v12, v0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "semanticsNode "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " has null parent"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ld1/r;->s(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public x()Landroid/view/inputmethod/InputMethodManager;
    .locals 1

    iget-object v0, p0, LA/A;->f:Ljava/lang/Object;

    invoke-interface {v0}, Lq2/f;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    return-object v0
.end method

.method public y()Ls0/H;
    .locals 1

    iget-object v0, p0, LA/A;->f:Ljava/lang/Object;

    check-cast v0, LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls0/H;

    return-object v0
.end method

.method public z()Z
    .locals 2

    iget-object v0, p0, LA/A;->f:Ljava/lang/Object;

    check-cast v0, LA/A;

    iget-object v0, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, Lu0/q0;

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iget-object v0, p0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, LA/A;

    iget-object v0, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, Lu0/q0;

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    xor-int/2addr v0, v1

    return v0
.end method
