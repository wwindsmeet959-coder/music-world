.class public final LI0/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LO1/e;
.implements Lj2/a;
.implements Lj2/d;


# instance fields
.field public final synthetic d:I

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 1

    iput p1, p0, LI0/h;->d:I

    sparse-switch p1, :sswitch_data_0

    .line 59
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 60
    new-instance p1, LH0/b;

    invoke-direct {p1}, LH0/b;-><init>()V

    iput-object p1, p0, LI0/h;->e:Ljava/lang/Object;

    .line 61
    new-instance p1, LH0/c;

    .line 62
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 63
    sget-object v0, LH0/a;->a:[I

    iput-object v0, p1, LH0/c;->a:[I

    .line 64
    sget-object v0, LH0/a;->b:[Ljava/lang/Object;

    iput-object v0, p1, LH0/c;->b:[Ljava/lang/Object;

    const/4 v0, 0x0

    .line 65
    iput v0, p1, LH0/c;->c:I

    .line 66
    iput-object p1, p0, LI0/h;->f:Ljava/lang/Object;

    .line 67
    new-instance p1, LI0/E;

    const/4 v0, 0x2

    .line 68
    invoke-direct {p1, v0}, LI0/E;-><init>(I)V

    .line 69
    iput-object p1, p0, LI0/h;->g:Ljava/lang/Object;

    return-void

    .line 70
    :sswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 71
    new-instance p1, LA/z;

    const/16 v0, 0x19

    invoke-direct {p1, v0, p0}, LA/z;-><init>(ILjava/lang/Object;)V

    iput-object p1, p0, LI0/h;->f:Ljava/lang/Object;

    return-void

    .line 72
    :sswitch_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 73
    new-instance p1, Ljava/util/WeakHashMap;

    invoke-direct {p1}, Ljava/util/WeakHashMap;-><init>()V

    iput-object p1, p0, LI0/h;->e:Ljava/lang/Object;

    .line 74
    new-instance p1, Ljava/util/WeakHashMap;

    invoke-direct {p1}, Ljava/util/WeakHashMap;-><init>()V

    iput-object p1, p0, LI0/h;->f:Ljava/lang/Object;

    .line 75
    new-instance p1, Ljava/util/WeakHashMap;

    invoke-direct {p1}, Ljava/util/WeakHashMap;-><init>()V

    iput-object p1, p0, LI0/h;->g:Ljava/lang/Object;

    return-void

    .line 76
    :sswitch_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 77
    new-instance p1, LI0/E;

    const/4 v0, 0x2

    .line 78
    invoke-direct {p1, v0}, LI0/E;-><init>(I)V

    .line 79
    iput-object p1, p0, LI0/h;->g:Ljava/lang/Object;

    return-void

    .line 80
    :sswitch_3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 81
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v0, LR/f;->a:LR/e;

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, LI0/h;->e:Ljava/lang/Object;

    .line 82
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI0/h;->f:Ljava/lang/Object;

    return-void

    :sswitch_data_0
    .sparse-switch
        0x1 -> :sswitch_3
        0x3 -> :sswitch_2
        0x5 -> :sswitch_1
        0xd -> :sswitch_0
    .end sparse-switch
.end method

.method public constructor <init>(LI0/M;LI0/h;)V
    .locals 1

    const/4 v0, 0x4

    iput v0, p0, LI0/h;->d:I

    .line 52
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 53
    iput-object p1, p0, LI0/h;->e:Ljava/lang/Object;

    .line 54
    iput-object p2, p0, LI0/h;->f:Ljava/lang/Object;

    .line 55
    invoke-interface {p1}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object p1

    iput-object p1, p0, LI0/h;->g:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LP1/n;Landroidx/lifecycle/V;Lr1/c;)V
    .locals 1

    const/16 v0, 0xf

    iput v0, p0, LI0/h;->d:I

    const-string v0, "extras"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LI0/h;->e:Ljava/lang/Object;

    .line 4
    iput-object p2, p0, LI0/h;->f:Ljava/lang/Object;

    .line 5
    iput-object p3, p0, LI0/h;->g:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LT1/l;LT1/i;I)V
    .locals 0

    iput p3, p0, LI0/h;->d:I

    packed-switch p3, :pswitch_data_0

    .line 41
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 42
    iput-object p1, p0, LI0/h;->e:Ljava/lang/Object;

    .line 43
    iput-object p2, p0, LI0/h;->f:Ljava/lang/Object;

    return-void

    .line 44
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 45
    iput-object p1, p0, LI0/h;->e:Ljava/lang/Object;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x9
        :pswitch_0
    .end packed-switch
.end method

.method public constructor <init>(Landroid/net/ConnectivityManager;LS1/k;)V
    .locals 2

    const/4 v0, 0x6

    iput v0, p0, LI0/h;->d:I

    .line 24
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 25
    iput-object p1, p0, LI0/h;->e:Ljava/lang/Object;

    .line 26
    iput-object p2, p0, LI0/h;->f:Ljava/lang/Object;

    .line 27
    new-instance p2, LO1/f;

    invoke-direct {p2, p0}, LO1/f;-><init>(LI0/h;)V

    iput-object p2, p0, LI0/h;->g:Ljava/lang/Object;

    .line 28
    new-instance v0, Landroid/net/NetworkRequest$Builder;

    invoke-direct {v0}, Landroid/net/NetworkRequest$Builder;-><init>()V

    const/16 v1, 0xc

    .line 29
    invoke-virtual {v0, v1}, Landroid/net/NetworkRequest$Builder;->addCapability(I)Landroid/net/NetworkRequest$Builder;

    move-result-object v0

    .line 30
    invoke-virtual {v0}, Landroid/net/NetworkRequest$Builder;->build()Landroid/net/NetworkRequest;

    move-result-object v0

    .line 31
    invoke-virtual {p1, v0, p2}, Landroid/net/ConnectivityManager;->registerNetworkCallback(Landroid/net/NetworkRequest;Landroid/net/ConnectivityManager$NetworkCallback;)V

    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .locals 3

    const/4 v0, 0x2

    iput v0, p0, LI0/h;->d:I

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    iput-object p1, p0, LI0/h;->e:Ljava/lang/Object;

    .line 18
    sget-object v0, Lq2/g;->e:Lq2/g;

    new-instance v1, LA/z;

    const/16 v2, 0xa

    invoke-direct {v1, v2, p0}, LA/z;-><init>(ILjava/lang/Object;)V

    invoke-static {v0, v1}, Lq2/a;->c(Lq2/g;LD2/a;)Lq2/f;

    move-result-object v0

    iput-object v0, p0, LI0/h;->f:Ljava/lang/Object;

    .line 19
    new-instance v0, LA/G;

    invoke-direct {v0, p1}, LA/G;-><init>(Landroid/view/View;)V

    iput-object v0, p0, LI0/h;->g:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Le0/b;)V
    .locals 1

    const/16 v0, 0xb

    iput v0, p0, LI0/h;->d:I

    .line 20
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 21
    iput-object p1, p0, LI0/h;->g:Ljava/lang/Object;

    .line 22
    new-instance p1, LA/G;

    const/16 v0, 0x19

    invoke-direct {p1, v0, p0}, LA/G;-><init>(ILjava/lang/Object;)V

    .line 23
    iput-object p1, p0, LI0/h;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lh1/m;LI0/E;Lm1/c;Ljava/util/Set;)V
    .locals 7

    const/16 v0, 0xc

    iput v0, p0, LI0/h;->d:I

    .line 32
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 33
    iput-object p2, p0, LI0/h;->e:Ljava/lang/Object;

    .line 34
    iput-object p1, p0, LI0/h;->f:Ljava/lang/Object;

    .line 35
    iput-object p3, p0, LI0/h;->g:Ljava/lang/Object;

    .line 36
    invoke-interface {p4}, Ljava/util/Set;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_1

    .line 37
    :cond_0
    invoke-interface {p4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [I

    .line 38
    new-instance v1, Ljava/lang/String;

    array-length p3, p2

    const/4 p4, 0x0

    invoke-direct {v1, p2, p4, p3}, Ljava/lang/String;-><init>([III)V

    .line 39
    new-instance v6, LV2/u;

    const/4 p2, 0x1

    invoke-direct {v6, v1, p2}, LV2/u;-><init>(Ljava/lang/String;I)V

    .line 40
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    const/4 v2, 0x0

    const/4 v4, 0x1

    const/4 v5, 0x1

    move-object v0, p0

    invoke-virtual/range {v0 .. v6}, LI0/h;->t(Ljava/lang/CharSequence;IIIZLm1/l;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LI0/h;->d:I

    iput-object p1, p0, LI0/h;->e:Ljava/lang/Object;

    iput-object p2, p0, LI0/h;->f:Ljava/lang/Object;

    iput-object p3, p0, LI0/h;->g:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 3

    const/16 v0, 0xa

    iput v0, p0, LI0/h;->d:I

    .line 46
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 47
    new-instance v0, LA/A;

    const/16 v1, 0xd

    const/4 v2, 0x0

    .line 48
    invoke-direct {v0, v1, v2}, LA/A;-><init>(IZ)V

    .line 49
    iput-object v0, p0, LI0/h;->f:Ljava/lang/Object;

    .line 50
    iput-object v0, p0, LI0/h;->g:Ljava/lang/Object;

    .line 51
    iput-object p1, p0, LI0/h;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ls0/r;)V
    .locals 1

    const/16 v0, 0xe

    iput v0, p0, LI0/h;->d:I

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI0/h;->e:Ljava/lang/Object;

    .line 7
    new-instance p1, Lo0/h;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Lo0/h;-><init>(I)V

    iput-object p1, p0, LI0/h;->f:Ljava/lang/Object;

    .line 8
    new-instance p1, Ll/u;

    .line 9
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 10
    sget-object v0, Ll/G;->a:[J

    iput-object v0, p1, Ll/u;->a:[J

    .line 11
    sget-object v0, Ll/m;->a:[J

    .line 12
    iput-object v0, p1, Ll/u;->b:[J

    .line 13
    sget-object v0, Lm/a;->c:[Ljava/lang/Object;

    iput-object v0, p1, Ll/u;->c:[Ljava/lang/Object;

    const/16 v0, 0xa

    .line 14
    invoke-static {v0}, Ll/G;->f(I)I

    move-result v0

    invoke-virtual {p1, v0}, Ll/u;->c(I)V

    .line 15
    iput-object p1, p0, LI0/h;->g:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lu0/D;)V
    .locals 1

    const/16 v0, 0x11

    iput v0, p0, LI0/h;->d:I

    .line 56
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI0/h;->e:Ljava/lang/Object;

    .line 57
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LI0/h;->f:Ljava/lang/Object;

    .line 58
    iput-object p1, p0, LI0/h;->g:Ljava/lang/Object;

    return-void
.end method

.method public static final a(LI0/h;Landroid/net/Network;Z)V
    .locals 7

    iget-object v0, p0, LI0/h;->e:Ljava/lang/Object;

    check-cast v0, Landroid/net/ConnectivityManager;

    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getAllNetworks()[Landroid/net/Network;

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_3

    aget-object v4, v0, v3

    invoke-static {v4, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    const/4 v6, 0x1

    if-eqz v5, :cond_0

    move v4, p2

    goto :goto_1

    :cond_0
    iget-object v5, p0, LI0/h;->e:Ljava/lang/Object;

    check-cast v5, Landroid/net/ConnectivityManager;

    invoke-virtual {v5, v4}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    move-result-object v4

    if-eqz v4, :cond_1

    const/16 v5, 0xc

    invoke-virtual {v4, v5}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    move-result v4

    if-eqz v4, :cond_1

    move v4, v6

    goto :goto_1

    :cond_1
    move v4, v2

    :goto_1
    if-eqz v4, :cond_2

    move v2, v6

    goto :goto_2

    :cond_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_3
    :goto_2
    iget-object p0, p0, LI0/h;->f:Ljava/lang/Object;

    check-cast p0, LS1/k;

    monitor-enter p0

    :try_start_0
    iget-object p1, p0, LS1/k;->d:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LF1/l;

    if-eqz p1, :cond_4

    iput-boolean v2, p0, LS1/k;->h:Z

    goto :goto_3

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_4
    invoke-virtual {p0}, LS1/k;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_3
    monitor-exit p0

    return-void

    :goto_4
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method


# virtual methods
.method public A()V
    .locals 4

    iget-object v0, p0, LI0/h;->e:Ljava/lang/Object;

    check-cast v0, LS/l;

    iget-object v1, v0, LS/l;->c:Ljava/util/LinkedHashMap;

    iget-object v2, p0, LI0/h;->f:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-interface {v1, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    if-eqz v1, :cond_0

    iget-object v3, p0, LI0/h;->g:Ljava/lang/Object;

    check-cast v3, LA/z;

    invoke-interface {v1, v3}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    :cond_0
    if-eqz v1, :cond_1

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_1

    iget-object v0, v0, LS/l;->c:Ljava/util/LinkedHashMap;

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-void
.end method

.method public B()V
    .locals 2

    iget-object v0, p0, LI0/h;->f:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, LI0/h;->g:Ljava/lang/Object;

    return-void

    :cond_0
    const-string v0, "empty stack"

    invoke-static {v0}, LJ/d;->Y(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public b(JLjava/util/List;Z)V
    .locals 20

    move-object/from16 v0, p0

    move-wide/from16 v1, p1

    iget-object v3, v0, LI0/h;->f:Ljava/lang/Object;

    check-cast v3, Lo0/h;

    iget-object v4, v0, LI0/h;->g:Ljava/lang/Object;

    check-cast v4, Ll/u;

    const/4 v5, 0x0

    iput v5, v4, Ll/u;->e:I

    iget-object v6, v4, Ll/u;->a:[J

    sget-object v7, Ll/G;->a:[J

    const-wide/16 v8, 0xff

    const/4 v10, 0x7

    if-eq v6, v7, :cond_0

    invoke-static {v6}, Lr2/k;->G([J)V

    iget-object v6, v4, Ll/u;->a:[J

    iget v7, v4, Ll/u;->d:I

    shr-int/lit8 v11, v7, 0x3

    and-int/2addr v7, v10

    shl-int/lit8 v7, v7, 0x3

    aget-wide v12, v6, v11

    shl-long v14, v8, v7

    not-long v8, v14

    and-long v7, v12, v8

    or-long/2addr v7, v14

    aput-wide v7, v6, v11

    :cond_0
    iget-object v6, v4, Ll/u;->c:[Ljava/lang/Object;

    iget v7, v4, Ll/u;->d:I

    invoke-static {v6, v5, v7}, Lr2/k;->F([Ljava/lang/Object;II)V

    iget v6, v4, Ll/u;->d:I

    invoke-static {v6}, Ll/G;->c(I)I

    move-result v6

    iget v7, v4, Ll/u;->e:I

    sub-int/2addr v6, v7

    iput v6, v4, Ll/u;->f:I

    invoke-interface/range {p3 .. p3}, Ljava/util/List;->size()I

    move-result v6

    const/4 v7, 0x1

    move-object v11, v3

    move v8, v5

    move v9, v7

    :goto_0
    if-ge v8, v6, :cond_8

    move-object/from16 v12, p3

    invoke-interface {v12, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LV/p;

    if-eqz v9, :cond_6

    iget-object v14, v11, Lo0/h;->a:LL/d;

    iget v15, v14, LL/d;->f:I

    if-lez v15, :cond_3

    iget-object v14, v14, LL/d;->d:[Ljava/lang/Object;

    move/from16 v18, v5

    :goto_1
    aget-object v19, v14, v18

    move-object/from16 v5, v19

    check-cast v5, Lo0/g;

    iget-object v5, v5, Lo0/g;->b:LV/p;

    invoke-static {v5, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    goto :goto_3

    :cond_1
    add-int/lit8 v5, v18, 0x1

    if-lt v5, v15, :cond_2

    goto :goto_2

    :cond_2
    move/from16 v18, v5

    const/4 v5, 0x0

    goto :goto_1

    :cond_3
    :goto_2
    const/16 v19, 0x0

    :goto_3
    move-object/from16 v5, v19

    check-cast v5, Lo0/g;

    if-eqz v5, :cond_5

    iput-boolean v7, v5, Lo0/g;->h:Z

    iget-object v11, v5, Lo0/g;->c:LN1/h;

    invoke-virtual {v11, v1, v2}, LN1/h;->c(J)V

    invoke-virtual {v4, v1, v2}, Ll/u;->b(J)Ljava/lang/Object;

    move-result-object v11

    if-nez v11, :cond_4

    new-instance v11, Ll/y;

    invoke-direct {v11}, Ll/y;-><init>()V

    invoke-virtual {v4, v1, v2, v11}, Ll/u;->d(JLl/y;)V

    :cond_4
    check-cast v11, Ll/y;

    invoke-virtual {v11, v5}, Ll/y;->a(Ljava/lang/Object;)V

    :goto_4
    move-object v11, v5

    goto :goto_5

    :cond_5
    const/4 v9, 0x0

    :cond_6
    new-instance v5, Lo0/g;

    invoke-direct {v5, v13}, Lo0/g;-><init>(LV/p;)V

    iget-object v13, v5, Lo0/g;->c:LN1/h;

    invoke-virtual {v13, v1, v2}, LN1/h;->c(J)V

    invoke-virtual {v4, v1, v2}, Ll/u;->b(J)Ljava/lang/Object;

    move-result-object v13

    if-nez v13, :cond_7

    new-instance v13, Ll/y;

    invoke-direct {v13}, Ll/y;-><init>()V

    invoke-virtual {v4, v1, v2, v13}, Ll/u;->d(JLl/y;)V

    :cond_7
    check-cast v13, Ll/y;

    invoke-virtual {v13, v5}, Ll/y;->a(Ljava/lang/Object;)V

    iget-object v11, v11, Lo0/h;->a:LL/d;

    invoke-virtual {v11, v5}, LL/d;->c(Ljava/lang/Object;)V

    goto :goto_4

    :goto_5
    add-int/lit8 v8, v8, 0x1

    const/4 v5, 0x0

    goto :goto_0

    :cond_8
    if-eqz p4, :cond_e

    iget-object v1, v4, Ll/u;->b:[J

    iget-object v2, v4, Ll/u;->c:[Ljava/lang/Object;

    iget-object v4, v4, Ll/u;->a:[J

    array-length v5, v4

    add-int/lit8 v5, v5, -0x2

    if-ltz v5, :cond_e

    const/4 v6, 0x0

    :goto_6
    aget-wide v8, v4, v6

    not-long v11, v8

    shl-long/2addr v11, v10

    and-long/2addr v11, v8

    const-wide v13, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long/2addr v11, v13

    cmp-long v11, v11, v13

    if-eqz v11, :cond_d

    sub-int v11, v6, v5

    not-int v11, v11

    ushr-int/lit8 v11, v11, 0x1f

    const/16 v12, 0x8

    rsub-int/lit8 v11, v11, 0x8

    const/4 v13, 0x0

    :goto_7
    if-ge v13, v11, :cond_c

    const-wide/16 v14, 0xff

    and-long v16, v8, v14

    const-wide/16 v18, 0x80

    cmp-long v16, v16, v18

    if-gez v16, :cond_b

    shl-int/lit8 v16, v6, 0x3

    add-int v16, v16, v13

    aget-wide v14, v1, v16

    aget-object v16, v2, v16

    move-object/from16 v10, v16

    check-cast v10, Ll/y;

    iget-object v12, v3, Lo0/h;->a:LL/d;

    iget v7, v12, LL/d;->f:I

    if-lez v7, :cond_a

    iget-object v12, v12, LL/d;->d:[Ljava/lang/Object;

    const/16 v18, 0x0

    :goto_8
    aget-object v19, v12, v18

    move-object/from16 v0, v19

    check-cast v0, Lo0/g;

    invoke-virtual {v0, v14, v15, v10}, Lo0/g;->i(JLl/y;)V

    move-object/from16 v16, v1

    const/4 v0, 0x1

    add-int/lit8 v1, v18, 0x1

    if-lt v1, v7, :cond_9

    goto :goto_9

    :cond_9
    move-object/from16 v0, p0

    move/from16 v18, v1

    move-object/from16 v1, v16

    goto :goto_8

    :cond_a
    move-object/from16 v16, v1

    const/4 v0, 0x1

    :goto_9
    const/16 v1, 0x8

    goto :goto_a

    :cond_b
    move-object/from16 v16, v1

    move v0, v7

    move v1, v12

    :goto_a
    shr-long/2addr v8, v1

    add-int/lit8 v13, v13, 0x1

    move v7, v0

    move v12, v1

    move-object/from16 v1, v16

    const/4 v10, 0x7

    move-object/from16 v0, p0

    goto :goto_7

    :cond_c
    move-object/from16 v16, v1

    move v0, v7

    move v1, v12

    if-ne v11, v1, :cond_e

    goto :goto_b

    :cond_d
    move-object/from16 v16, v1

    move v0, v7

    :goto_b
    if-eq v6, v5, :cond_e

    add-int/lit8 v6, v6, 0x1

    move v7, v0

    move-object/from16 v1, v16

    const/4 v10, 0x7

    move-object/from16 v0, p0

    goto :goto_6

    :cond_e
    return-void
.end method

.method public c()V
    .locals 1

    iget-object v0, p0, LI0/h;->f:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    iget-object v0, p0, LI0/h;->e:Ljava/lang/Object;

    check-cast v0, Lu0/D;

    iput-object v0, p0, LI0/h;->g:Ljava/lang/Object;

    iget-object v0, p0, LI0/h;->e:Ljava/lang/Object;

    check-cast v0, Lu0/D;

    invoke-virtual {v0}, Lu0/D;->L()V

    return-void
.end method

.method public d(LA/A;Z)Z
    .locals 9

    iget-object v0, p0, LI0/h;->f:Ljava/lang/Object;

    check-cast v0, Lo0/h;

    iget-object v1, p1, LA/A;->e:Ljava/lang/Object;

    check-cast v1, Ll/n;

    iget-object v2, p0, LI0/h;->e:Ljava/lang/Object;

    check-cast v2, Ls0/r;

    invoke-virtual {v0, v1, v2, p1, p2}, Lo0/h;->a(Ll/n;Ls0/r;LA/A;Z)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    return v2

    :cond_0
    iget-object v1, v0, Lo0/h;->a:LL/d;

    iget v3, v1, LL/d;->f:I

    const/4 v4, 0x1

    if-lez v3, :cond_4

    iget-object v5, v1, LL/d;->d:[Ljava/lang/Object;

    move v6, v2

    move v7, v6

    :cond_1
    aget-object v8, v5, v6

    check-cast v8, Lo0/g;

    invoke-virtual {v8, p1, p2}, Lo0/g;->h(LA/A;Z)Z

    move-result v8

    if-nez v8, :cond_3

    if-eqz v7, :cond_2

    goto :goto_0

    :cond_2
    move v7, v2

    goto :goto_1

    :cond_3
    :goto_0
    move v7, v4

    :goto_1
    add-int/lit8 v6, v6, 0x1

    if-lt v6, v3, :cond_1

    goto :goto_2

    :cond_4
    move v7, v2

    :goto_2
    iget p2, v1, LL/d;->f:I

    if-lez p2, :cond_8

    iget-object v1, v1, LL/d;->d:[Ljava/lang/Object;

    move v3, v2

    move v5, v3

    :cond_5
    aget-object v6, v1, v3

    check-cast v6, Lo0/g;

    invoke-virtual {v6, p1}, Lo0/g;->g(LA/A;)Z

    move-result v6

    if-nez v6, :cond_7

    if-eqz v5, :cond_6

    goto :goto_3

    :cond_6
    move v5, v2

    goto :goto_4

    :cond_7
    :goto_3
    move v5, v4

    :goto_4
    add-int/lit8 v3, v3, 0x1

    if-lt v3, p2, :cond_5

    goto :goto_5

    :cond_8
    move v5, v2

    :goto_5
    invoke-virtual {v0, p1}, Lo0/h;->c(LA/A;)V

    if-nez v5, :cond_9

    if-eqz v7, :cond_a

    :cond_9
    move v2, v4

    :cond_a
    return v2
.end method

.method public e()Z
    .locals 7

    iget-object v0, p0, LI0/h;->e:Ljava/lang/Object;

    check-cast v0, Landroid/net/ConnectivityManager;

    invoke-virtual {v0}, Landroid/net/ConnectivityManager;->getAllNetworks()[Landroid/net/Network;

    move-result-object v1

    array-length v2, v1

    const/4 v3, 0x0

    move v4, v3

    :goto_0
    if-ge v4, v2, :cond_1

    aget-object v5, v1, v4

    invoke-virtual {v0, v5}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    move-result-object v5

    if-eqz v5, :cond_0

    const/16 v6, 0xc

    invoke-virtual {v5, v6}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    move-result v5

    if-eqz v5, :cond_0

    const/4 v3, 0x1

    goto :goto_1

    :cond_0
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    return v3
.end method

.method public f(JJLw2/c;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p5, Ln0/a;

    if-eqz v0, :cond_0

    move-object v0, p5

    check-cast v0, Ln0/a;

    iget v1, v0, Ln0/a;->f:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Ln0/a;->f:I

    :goto_0
    move-object v6, v0

    goto :goto_1

    :cond_0
    new-instance v0, Ln0/a;

    invoke-direct {v0, p0, p5}, Ln0/a;-><init>(LI0/h;Lw2/c;)V

    goto :goto_0

    :goto_1
    iget-object p5, v6, Ln0/a;->d:Ljava/lang/Object;

    sget-object v0, Lv2/a;->d:Lv2/a;

    iget v1, v6, Ln0/a;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_2

    if-ne v1, v2, :cond_1

    invoke-static {p5}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p5}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p5, p0, LI0/h;->e:Ljava/lang/Object;

    check-cast p5, Ln0/e;

    const/4 v1, 0x0

    if-eqz p5, :cond_3

    iget-boolean v3, p5, LV/p;->p:Z

    if-eqz v3, :cond_3

    invoke-static {p5}, Lu0/f;->k(Lu0/p0;)Lu0/p0;

    move-result-object p5

    move-object v1, p5

    check-cast v1, Ln0/e;

    :cond_3
    if-eqz v1, :cond_5

    iput v2, v6, Ln0/a;->f:I

    move-wide v2, p1

    move-wide v4, p3

    invoke-virtual/range {v1 .. v6}, Ln0/e;->J0(JJLw2/c;)Ljava/lang/Object;

    move-result-object p5

    if-ne p5, v0, :cond_4

    return-object v0

    :cond_4
    :goto_2
    check-cast p5, LP0/o;

    iget-wide p1, p5, LP0/o;->a:J

    goto :goto_3

    :cond_5
    const-wide/16 p1, 0x0

    :goto_3
    new-instance p3, LP0/o;

    invoke-direct {p3, p1, p2}, LP0/o;-><init>(J)V

    return-object p3
.end method

.method public g(JLw2/c;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p3, Ln0/b;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Ln0/b;

    iget v1, v0, Ln0/b;->f:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Ln0/b;->f:I

    goto :goto_0

    :cond_0
    new-instance v0, Ln0/b;

    invoke-direct {v0, p0, p3}, Ln0/b;-><init>(LI0/h;Lw2/c;)V

    :goto_0
    iget-object p3, v0, Ln0/b;->d:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Ln0/b;->f:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p3, p0, LI0/h;->e:Ljava/lang/Object;

    check-cast p3, Ln0/e;

    const/4 v2, 0x0

    if-eqz p3, :cond_3

    iget-boolean v4, p3, LV/p;->p:Z

    if-eqz v4, :cond_3

    invoke-static {p3}, Lu0/f;->k(Lu0/p0;)Lu0/p0;

    move-result-object p3

    move-object v2, p3

    check-cast v2, Ln0/e;

    :cond_3
    if-eqz v2, :cond_5

    iput v3, v0, Ln0/b;->f:I

    invoke-virtual {v2, p1, p2, v0}, Ln0/e;->L0(JLu2/d;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_4

    return-object v1

    :cond_4
    :goto_1
    check-cast p3, LP0/o;

    iget-wide p1, p3, LP0/o;->a:J

    goto :goto_2

    :cond_5
    const-wide/16 p1, 0x0

    :goto_2
    new-instance p3, LP0/o;

    invoke-direct {p3, p1, p2}, LP0/o;-><init>(J)V

    return-object p3
.end method

.method public h(Ljava/lang/Object;)V
    .locals 2

    iget-object v0, p0, LI0/h;->f:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    iget-object v1, p0, LI0/h;->g:Ljava/lang/Object;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iput-object p1, p0, LI0/h;->g:Ljava/lang/Object;

    return-void
.end method

.method public i()Ljava/lang/Object;
    .locals 4

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->getId()J

    move-result-wide v0

    sget-wide v2, LJ/b;->a:J

    cmp-long v2, v0, v2

    if-nez v2, :cond_0

    iget-object v0, p0, LI0/h;->g:Ljava/lang/Object;

    goto :goto_0

    :cond_0
    iget-object v2, p0, LI0/h;->e:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LR/e;

    invoke-virtual {v2, v0, v1}, LR/e;->a(J)I

    move-result v0

    if-ltz v0, :cond_1

    iget-object v1, v2, LR/e;->c:[Ljava/lang/Object;

    aget-object v0, v1, v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public j()Lc0/r;
    .locals 1

    iget-object v0, p0, LI0/h;->g:Ljava/lang/Object;

    check-cast v0, Le0/b;

    iget-object v0, v0, Le0/b;->d:Le0/a;

    iget-object v0, v0, Le0/a;->c:Lc0/r;

    return-object v0
.end method

.method public k()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LI0/h;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public l()LP0/b;
    .locals 1

    iget-object v0, p0, LI0/h;->g:Ljava/lang/Object;

    check-cast v0, Le0/b;

    iget-object v0, v0, Le0/b;->d:Le0/a;

    iget-object v0, v0, Le0/a;->a:LP0/b;

    return-object v0
.end method

.method public m()Lf0/b;
    .locals 1

    iget-object v0, p0, LI0/h;->f:Ljava/lang/Object;

    check-cast v0, Lf0/b;

    return-object v0
.end method

.method public n()LP0/k;
    .locals 1

    iget-object v0, p0, LI0/h;->g:Ljava/lang/Object;

    check-cast v0, Le0/b;

    iget-object v0, v0, Le0/b;->d:Le0/a;

    iget-object v0, v0, Le0/a;->b:LP0/k;

    return-object v0
.end method

.method public o()J
    .locals 2

    iget-object v0, p0, LI0/h;->g:Ljava/lang/Object;

    check-cast v0, Le0/b;

    iget-object v0, v0, Le0/b;->d:Le0/a;

    iget-wide v0, v0, Le0/a;->d:J

    return-wide v0
.end method

.method public p(LE2/f;Ljava/lang/String;)Landroidx/lifecycle/T;
    .locals 5

    const-string v0, "key"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LI0/h;->e:Ljava/lang/Object;

    check-cast v0, LP1/n;

    iget-object v0, v0, LP1/n;->a:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/lifecycle/T;

    iget-object v2, p1, LE2/f;->a:Ljava/lang/Class;

    const-string v3, "jClass"

    invoke-static {v3, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v3, LE2/f;->b:Ljava/util/Map;

    const-string v4, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>"

    invoke-static {v4, v3}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v2

    invoke-static {v2, v1}, LE2/A;->e(ILjava/lang/Object;)Z

    move-result v2

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Ljava/lang/Class;->isPrimitive()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-static {v2}, LE2/x;->a(Ljava/lang/Class;)LE2/f;

    move-result-object v2

    invoke-static {v2}, LE1/b;->L(LL2/b;)Ljava/lang/Class;

    move-result-object v2

    :cond_1
    invoke-virtual {v2, v1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v2

    :goto_0
    iget-object v3, p0, LI0/h;->f:Ljava/lang/Object;

    check-cast v3, Landroidx/lifecycle/V;

    if-eqz v2, :cond_3

    instance-of p1, v3, Landroidx/lifecycle/Q;

    if-eqz p1, :cond_2

    check-cast v3, Landroidx/lifecycle/Q;

    invoke-static {v1}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object p1, v3, Landroidx/lifecycle/Q;->d:Landroidx/lifecycle/v;

    if-eqz p1, :cond_2

    iget-object p2, v3, Landroidx/lifecycle/Q;->e:Lx1/e;

    invoke-static {p2}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-static {v1, p2, p1}, Landroidx/lifecycle/N;->b(Landroidx/lifecycle/T;Lx1/e;Landroidx/lifecycle/v;)V

    :cond_2
    const-string p1, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel"

    invoke-static {p1, v1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    return-object v1

    :cond_3
    new-instance v1, Lr1/d;

    iget-object v2, p0, LI0/h;->g:Ljava/lang/Object;

    check-cast v2, Lr1/c;

    invoke-direct {v1, v2}, Lr1/d;-><init>(Lr1/c;)V

    sget-object v2, Ls1/c;->d:Ls1/c;

    iget-object v4, v1, Lr1/c;->a:Ljava/util/LinkedHashMap;

    invoke-interface {v4, v2, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_0
    invoke-interface {v3, p1, v1}, Landroidx/lifecycle/V;->b(LE2/f;Lr1/d;)Landroidx/lifecycle/T;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/AbstractMethodError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    :try_start_1
    invoke-static {p1}, LE1/b;->K(LL2/b;)Ljava/lang/Class;

    move-result-object v2

    invoke-interface {v3, v2, v1}, Landroidx/lifecycle/V;->c(Ljava/lang/Class;Lr1/c;)Landroidx/lifecycle/T;

    move-result-object p1
    :try_end_1
    .catch Ljava/lang/AbstractMethodError; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    invoke-static {p1}, LE1/b;->K(LL2/b;)Ljava/lang/Class;

    move-result-object p1

    invoke-interface {v3, p1}, Landroidx/lifecycle/V;->a(Ljava/lang/Class;)Landroidx/lifecycle/T;

    move-result-object p1

    :goto_1
    const-string v1, "viewModel"

    invoke-static {v1, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroidx/lifecycle/T;

    if-eqz p2, :cond_4

    invoke-virtual {p2}, Landroidx/lifecycle/T;->c()V

    :cond_4
    return-object p1
.end method

.method public q(Ljava/lang/CharSequence;IILm1/q;)Z
    .locals 7

    const/4 v0, 0x1

    iget v1, p4, Lm1/q;->c:I

    and-int/lit8 v1, v1, 0x3

    const/4 v2, 0x2

    const/4 v3, 0x0

    if-nez v1, :cond_4

    iget-object v1, p0, LI0/h;->g:Ljava/lang/Object;

    check-cast v1, Lm1/c;

    invoke-virtual {p4}, Lm1/q;->c()Ln1/a;

    move-result-object v4

    const/16 v5, 0x8

    invoke-virtual {v4, v5}, Ln1/c;->a(I)I

    move-result v5

    if-eqz v5, :cond_0

    iget-object v6, v4, Ln1/c;->g:Ljava/lang/Object;

    check-cast v6, Ljava/nio/ByteBuffer;

    iget v4, v4, Ln1/c;->d:I

    add-int/2addr v5, v4

    invoke-virtual {v6, v5}, Ljava/nio/ByteBuffer;->getShort(I)S

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, Lm1/c;->b:Ljava/lang/ThreadLocal;

    invoke-virtual {v4}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_1

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v5}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    :cond_1
    invoke-virtual {v4}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->setLength(I)V

    :goto_0
    if-ge p2, p3, :cond_2

    invoke-interface {p1, p2}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/2addr p2, v0

    goto :goto_0

    :cond_2
    iget-object p1, v1, Lm1/c;->a:Landroid/text/TextPaint;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    sget p3, LX0/d;->a:I

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->hasGlyph(Ljava/lang/String;)Z

    move-result p1

    iget p2, p4, Lm1/q;->c:I

    and-int/lit8 p2, p2, 0x4

    if-eqz p1, :cond_3

    or-int/lit8 p1, p2, 0x2

    goto :goto_1

    :cond_3
    or-int/lit8 p1, p2, 0x1

    :goto_1
    iput p1, p4, Lm1/q;->c:I

    :cond_4
    iget p1, p4, Lm1/q;->c:I

    and-int/lit8 p1, p1, 0x3

    if-ne p1, v2, :cond_5

    goto :goto_2

    :cond_5
    move v0, v3

    :goto_2
    return v0
.end method

.method public r()Z
    .locals 2

    iget-object v0, p0, LI0/h;->e:Ljava/lang/Object;

    check-cast v0, LI0/M;

    invoke-interface {v0}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, LI0/h;->g:Ljava/lang/Object;

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LI0/h;->f:Ljava/lang/Object;

    check-cast v0, LI0/h;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LI0/h;->r()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method public s()V
    .locals 1

    iget-object v0, p0, LI0/h;->e:Ljava/lang/Object;

    check-cast v0, Lu0/D;

    iget-object v0, v0, Lu0/D;->l:Lv0/t;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lv0/t;->w()V

    :cond_0
    return-void
.end method

.method public shutdown()V
    .locals 2

    iget-object v0, p0, LI0/h;->e:Ljava/lang/Object;

    check-cast v0, Landroid/net/ConnectivityManager;

    iget-object v1, p0, LI0/h;->g:Ljava/lang/Object;

    check-cast v1, LO1/f;

    invoke-virtual {v0, v1}, Landroid/net/ConnectivityManager;->unregisterNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V

    return-void
.end method

.method public t(Ljava/lang/CharSequence;IIIZLm1/l;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p3

    move/from16 v3, p4

    move-object/from16 v4, p6

    new-instance v5, LH0/b;

    iget-object v6, v0, LI0/h;->f:Ljava/lang/Object;

    check-cast v6, Lh1/m;

    iget-object v6, v6, Lh1/m;->f:Ljava/lang/Object;

    check-cast v6, Lm1/p;

    invoke-direct {v5, v6}, LH0/b;-><init>(Lm1/p;)V

    invoke-static/range {p1 .. p2}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    move-result v6

    const/4 v7, 0x1

    const/4 v8, 0x0

    move v9, v6

    move v11, v7

    move v10, v8

    move/from16 v6, p2

    :cond_0
    :goto_0
    move v8, v6

    :goto_1
    const/4 v12, 0x2

    if-ge v6, v2, :cond_f

    if-ge v10, v3, :cond_f

    if-eqz v11, :cond_f

    iget-object v13, v5, LH0/b;->f:Ljava/lang/Object;

    check-cast v13, Lm1/p;

    iget-object v13, v13, Lm1/p;->a:Landroid/util/SparseArray;

    if-nez v13, :cond_1

    const/4 v13, 0x0

    goto :goto_2

    :cond_1
    invoke-virtual {v13, v9}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lm1/p;

    :goto_2
    iget v14, v5, LH0/b;->b:I

    const/4 v15, 0x3

    if-eq v14, v12, :cond_3

    if-nez v13, :cond_2

    invoke-virtual {v5}, LH0/b;->d()V

    :goto_3
    move v13, v7

    goto :goto_6

    :cond_2
    iput v12, v5, LH0/b;->b:I

    iput-object v13, v5, LH0/b;->f:Ljava/lang/Object;

    iput v7, v5, LH0/b;->d:I

    :goto_4
    move v13, v12

    goto :goto_6

    :cond_3
    if-eqz v13, :cond_4

    iput-object v13, v5, LH0/b;->f:Ljava/lang/Object;

    iget v13, v5, LH0/b;->d:I

    add-int/2addr v13, v7

    iput v13, v5, LH0/b;->d:I

    goto :goto_4

    :cond_4
    const v13, 0xfe0e

    if-ne v9, v13, :cond_5

    invoke-virtual {v5}, LH0/b;->d()V

    goto :goto_3

    :cond_5
    const v13, 0xfe0f

    if-ne v9, v13, :cond_6

    goto :goto_4

    :cond_6
    iget-object v13, v5, LH0/b;->f:Ljava/lang/Object;

    check-cast v13, Lm1/p;

    iget-object v14, v13, Lm1/p;->b:Lm1/q;

    if-eqz v14, :cond_9

    iget v14, v5, LH0/b;->d:I

    if-ne v14, v7, :cond_8

    invoke-virtual {v5}, LH0/b;->e()Z

    move-result v13

    if-eqz v13, :cond_7

    iget-object v13, v5, LH0/b;->f:Ljava/lang/Object;

    check-cast v13, Lm1/p;

    iput-object v13, v5, LH0/b;->g:Ljava/lang/Object;

    invoke-virtual {v5}, LH0/b;->d()V

    :goto_5
    move v13, v15

    goto :goto_6

    :cond_7
    invoke-virtual {v5}, LH0/b;->d()V

    goto :goto_3

    :cond_8
    iput-object v13, v5, LH0/b;->g:Ljava/lang/Object;

    invoke-virtual {v5}, LH0/b;->d()V

    goto :goto_5

    :cond_9
    invoke-virtual {v5}, LH0/b;->d()V

    goto :goto_3

    :goto_6
    iput v9, v5, LH0/b;->c:I

    if-eq v13, v7, :cond_e

    if-eq v13, v12, :cond_c

    if-eq v13, v15, :cond_a

    goto :goto_1

    :cond_a
    if-nez p5, :cond_b

    iget-object v12, v5, LH0/b;->g:Ljava/lang/Object;

    check-cast v12, Lm1/p;

    iget-object v12, v12, Lm1/p;->b:Lm1/q;

    invoke-virtual {v0, v1, v8, v6, v12}, LI0/h;->q(Ljava/lang/CharSequence;IILm1/q;)Z

    move-result v12

    if-nez v12, :cond_0

    :cond_b
    iget-object v11, v5, LH0/b;->g:Ljava/lang/Object;

    check-cast v11, Lm1/p;

    iget-object v11, v11, Lm1/p;->b:Lm1/q;

    invoke-interface {v4, v1, v8, v6, v11}, Lm1/l;->k(Ljava/lang/CharSequence;IILm1/q;)Z

    move-result v11

    add-int/lit8 v10, v10, 0x1

    goto/16 :goto_0

    :cond_c
    invoke-static {v9}, Ljava/lang/Character;->charCount(I)I

    move-result v12

    add-int/2addr v12, v6

    if-ge v12, v2, :cond_d

    invoke-static {v1, v12}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    move-result v6

    move v9, v6

    :cond_d
    move v6, v12

    goto/16 :goto_1

    :cond_e
    invoke-static {v1, v8}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    move-result v6

    invoke-static {v6}, Ljava/lang/Character;->charCount(I)I

    move-result v6

    add-int/2addr v6, v8

    if-ge v6, v2, :cond_0

    invoke-static {v1, v6}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    move-result v8

    move v9, v8

    goto/16 :goto_0

    :cond_f
    iget v2, v5, LH0/b;->b:I

    if-ne v2, v12, :cond_12

    iget-object v2, v5, LH0/b;->f:Ljava/lang/Object;

    check-cast v2, Lm1/p;

    iget-object v2, v2, Lm1/p;->b:Lm1/q;

    if-eqz v2, :cond_12

    iget v2, v5, LH0/b;->d:I

    if-gt v2, v7, :cond_10

    invoke-virtual {v5}, LH0/b;->e()Z

    move-result v2

    if-eqz v2, :cond_12

    :cond_10
    if-ge v10, v3, :cond_12

    if-eqz v11, :cond_12

    if-nez p5, :cond_11

    iget-object v2, v5, LH0/b;->f:Ljava/lang/Object;

    check-cast v2, Lm1/p;

    iget-object v2, v2, Lm1/p;->b:Lm1/q;

    invoke-virtual {v0, v1, v8, v6, v2}, LI0/h;->q(Ljava/lang/CharSequence;IILm1/q;)Z

    move-result v2

    if-nez v2, :cond_12

    :cond_11
    iget-object v2, v5, LH0/b;->f:Ljava/lang/Object;

    check-cast v2, Lm1/p;

    iget-object v2, v2, Lm1/p;->b:Lm1/q;

    invoke-interface {v4, v1, v8, v6, v2}, Lm1/l;->k(Ljava/lang/CharSequence;IILm1/q;)Z

    :cond_12
    invoke-interface/range {p6 .. p6}, Lm1/l;->d()Ljava/lang/Object;

    move-result-object v1

    return-object v1
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    iget v0, p0, LI0/h;->d:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    new-instance v0, Ljava/lang/StringBuilder;

    const/16 v1, 0x20

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    iget-object v1, p0, LI0/h;->e:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7b

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v1, p0, LI0/h;->f:Ljava/lang/Object;

    check-cast v1, LA/A;

    iget-object v1, v1, LA/A;->e:Ljava/lang/Object;

    check-cast v1, LA/A;

    const-string v2, ""

    :goto_0
    if-eqz v1, :cond_1

    iget-object v3, v1, LA/A;->f:Ljava/lang/Object;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->isArray()Z

    move-result v2

    if-eqz v2, :cond_0

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Ljava/util/Arrays;->deepToString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v3

    const/4 v4, 0x1

    sub-int/2addr v3, v4

    invoke-virtual {v0, v2, v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_0
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :goto_1
    iget-object v1, v1, LA/A;->e:Ljava/lang/Object;

    check-cast v1, LA/A;

    const-string v2, ", "

    goto :goto_0

    :cond_1
    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_0
    .end packed-switch
.end method

.method public u(Ljava/lang/Object;)V
    .locals 5

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->getId()J

    move-result-wide v0

    sget-wide v2, LJ/b;->a:J

    cmp-long v2, v0, v2

    if-nez v2, :cond_0

    iput-object p1, p0, LI0/h;->g:Ljava/lang/Object;

    goto :goto_0

    :cond_0
    iget-object v2, p0, LI0/h;->f:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iget-object v3, p0, LI0/h;->e:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LR/e;

    invoke-virtual {v3, v0, v1}, LR/e;->a(J)I

    move-result v4

    if-gez v4, :cond_1

    iget-object v4, p0, LI0/h;->e:Ljava/lang/Object;

    check-cast v4, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v3, v0, v1, p1}, LR/e;->b(JLjava/lang/Object;)LR/e;

    move-result-object p1

    invoke-virtual {v4, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    :goto_0
    return-void

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    :try_start_1
    iget-object v0, v3, LR/e;->c:[Ljava/lang/Object;

    aput-object p1, v0, v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v2

    return-void

    :goto_1
    monitor-exit v2

    throw p1
.end method

.method public v(Lc0/r;)V
    .locals 1

    iget-object v0, p0, LI0/h;->g:Ljava/lang/Object;

    check-cast v0, Le0/b;

    iget-object v0, v0, Le0/b;->d:Le0/a;

    iput-object p1, v0, Le0/a;->c:Lc0/r;

    return-void
.end method

.method public w(LP0/b;)V
    .locals 1

    iget-object v0, p0, LI0/h;->g:Ljava/lang/Object;

    check-cast v0, Le0/b;

    iget-object v0, v0, Le0/b;->d:Le0/a;

    iput-object p1, v0, Le0/a;->a:LP0/b;

    return-void
.end method

.method public x(Lf0/b;)V
    .locals 0

    iput-object p1, p0, LI0/h;->f:Ljava/lang/Object;

    return-void
.end method

.method public y(LP0/k;)V
    .locals 1

    iget-object v0, p0, LI0/h;->g:Ljava/lang/Object;

    check-cast v0, Le0/b;

    iget-object v0, v0, Le0/b;->d:Le0/a;

    iput-object p1, v0, Le0/a;->b:LP0/k;

    return-void
.end method

.method public z(J)V
    .locals 1

    iget-object v0, p0, LI0/h;->g:Ljava/lang/Object;

    check-cast v0, Le0/b;

    iget-object v0, v0, Le0/b;->d:Le0/a;

    iput-wide p1, v0, Le0/a;->d:J

    return-void
.end method
