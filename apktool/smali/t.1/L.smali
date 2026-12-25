.class public final Lt/L;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:[I

.field public final synthetic f:I

.field public final synthetic g:I

.field public final synthetic h:I

.field public final synthetic i:[Ls0/Q;

.field public final synthetic j:Lt/N;

.field public final synthetic k:I

.field public final synthetic l:Ls0/J;

.field public final synthetic m:[I


# direct methods
.method public constructor <init>([IIII[Ls0/Q;Lt/N;ILs0/J;[I)V
    .locals 0

    iput-object p1, p0, Lt/L;->e:[I

    iput p2, p0, Lt/L;->f:I

    iput p3, p0, Lt/L;->g:I

    iput p4, p0, Lt/L;->h:I

    iput-object p5, p0, Lt/L;->i:[Ls0/Q;

    iput-object p6, p0, Lt/L;->j:Lt/N;

    iput p7, p0, Lt/L;->k:I

    iput-object p8, p0, Lt/L;->l:Ls0/J;

    iput-object p9, p0, Lt/L;->m:[I

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    check-cast p1, Ls0/P;

    iget-object v0, p0, Lt/L;->e:[I

    if-eqz v0, :cond_0

    iget v1, p0, Lt/L;->f:I

    aget v0, v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget v1, p0, Lt/L;->g:I

    move v2, v1

    :goto_1
    iget v3, p0, Lt/L;->h:I

    if-ge v2, v3, :cond_4

    iget-object v3, p0, Lt/L;->i:[Ls0/Q;

    aget-object v3, v3, v2

    invoke-static {v3}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v3}, Ls0/Q;->j()Ljava/lang/Object;

    move-result-object v4

    instance-of v5, v4, Lt/c0;

    if-eqz v5, :cond_1

    check-cast v4, Lt/c0;

    goto :goto_2

    :cond_1
    const/4 v4, 0x0

    :goto_2
    iget-object v5, p0, Lt/L;->l:Ls0/J;

    invoke-interface {v5}, Ls0/o;->getLayoutDirection()LP0/k;

    iget-object v5, p0, Lt/L;->j:Lt/N;

    if-eqz v4, :cond_2

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, v4, Lt/c0;->c:Lt/b;

    if-nez v4, :cond_3

    :cond_2
    iget-object v4, v5, Lt/N;->d:Lt/z;

    :cond_3
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3}, Ls0/Q;->m0()I

    move-result v5

    iget v6, p0, Lt/L;->k:I

    sub-int/2addr v6, v5

    sget-object v5, LP0/k;->d:LP0/k;

    invoke-virtual {v4, v6, v5}, Lt/b;->c(ILP0/k;)I

    move-result v4

    add-int/2addr v4, v0

    iget-object v5, p0, Lt/L;->m:[I

    sub-int v6, v2, v1

    aget v5, v5, v6

    invoke-static {p1, v3, v5, v4}, Ls0/P;->d(Ls0/P;Ls0/Q;II)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_4
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
