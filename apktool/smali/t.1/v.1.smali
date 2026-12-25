.class public final Lt/v;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:[Ls0/Q;

.field public final synthetic f:Lt/w;

.field public final synthetic g:I

.field public final synthetic h:Ls0/J;

.field public final synthetic i:[I


# direct methods
.method public constructor <init>([Ls0/Q;Lt/w;ILs0/J;[I)V
    .locals 0

    iput-object p1, p0, Lt/v;->e:[Ls0/Q;

    iput-object p2, p0, Lt/v;->f:Lt/w;

    iput p3, p0, Lt/v;->g:I

    iput-object p4, p0, Lt/v;->h:Ls0/J;

    iput-object p5, p0, Lt/v;->i:[I

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    check-cast p1, Ls0/P;

    iget-object v0, p0, Lt/v;->e:[Ls0/Q;

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    move v4, v3

    :goto_0
    if-ge v3, v1, :cond_3

    aget-object v5, v0, v3

    add-int/lit8 v6, v4, 0x1

    invoke-static {v5}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v5}, Ls0/Q;->j()Ljava/lang/Object;

    move-result-object v7

    instance-of v8, v7, Lt/c0;

    const/4 v9, 0x0

    if-eqz v8, :cond_0

    check-cast v7, Lt/c0;

    goto :goto_1

    :cond_0
    move-object v7, v9

    :goto_1
    iget-object v8, p0, Lt/v;->h:Ls0/J;

    invoke-interface {v8}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v8

    iget-object v10, p0, Lt/v;->f:Lt/w;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz v7, :cond_1

    iget-object v9, v7, Lt/c0;->c:Lt/b;

    :cond_1
    iget v7, p0, Lt/v;->g:I

    if-eqz v9, :cond_2

    iget v10, v5, Ls0/Q;->d:I

    sub-int/2addr v7, v10

    invoke-virtual {v9, v7, v8}, Lt/b;->c(ILP0/k;)I

    move-result v7

    goto :goto_2

    :cond_2
    iget v9, v5, Ls0/Q;->d:I

    sub-int/2addr v7, v9

    iget-object v9, v10, Lt/w;->b:LV/g;

    invoke-virtual {v9, v2, v7, v8}, LV/g;->a(IILP0/k;)I

    move-result v7

    :goto_2
    iget-object v8, p0, Lt/v;->i:[I

    aget v4, v8, v4

    invoke-static {p1, v5, v7, v4}, Ls0/P;->d(Ls0/P;Ls0/Q;II)V

    add-int/lit8 v3, v3, 0x1

    move v4, v6

    goto :goto_0

    :cond_3
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
