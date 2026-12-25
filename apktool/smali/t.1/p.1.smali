.class public final Lt/p;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:[Ls0/Q;

.field public final synthetic f:Ljava/util/List;

.field public final synthetic g:Ls0/J;

.field public final synthetic h:LE2/u;

.field public final synthetic i:LE2/u;

.field public final synthetic j:Lt/q;


# direct methods
.method public constructor <init>([Ls0/Q;Ljava/util/List;Ls0/J;LE2/u;LE2/u;Lt/q;)V
    .locals 0

    iput-object p1, p0, Lt/p;->e:[Ls0/Q;

    iput-object p2, p0, Lt/p;->f:Ljava/util/List;

    iput-object p3, p0, Lt/p;->g:Ls0/J;

    iput-object p4, p0, Lt/p;->h:LE2/u;

    iput-object p5, p0, Lt/p;->i:LE2/u;

    iput-object p6, p0, Lt/p;->j:Lt/q;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    check-cast p1, Ls0/P;

    iget-object v7, p0, Lt/p;->e:[Ls0/Q;

    array-length v8, v7

    const/4 v0, 0x0

    move v9, v0

    :goto_0
    if-ge v9, v8, :cond_0

    aget-object v1, v7, v9

    add-int/lit8 v10, v0, 0x1

    const-string v2, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable"

    invoke-static {v2, v1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v2, p0, Lt/p;->f:Ljava/util/List;

    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Ls0/G;

    iget-object v0, p0, Lt/p;->g:Ls0/J;

    invoke-interface {v0}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v3

    iget-object v0, p0, Lt/p;->h:LE2/u;

    iget v4, v0, LE2/u;->d:I

    iget-object v0, p0, Lt/p;->i:LE2/u;

    iget v5, v0, LE2/u;->d:I

    iget-object v0, p0, Lt/p;->j:Lt/q;

    iget-object v6, v0, Lt/q;->a:LV/d;

    move-object v0, p1

    invoke-static/range {v0 .. v6}, Lt/n;->b(Ls0/P;Ls0/Q;Ls0/G;LP0/k;IILV/d;)V

    add-int/lit8 v9, v9, 0x1

    move v0, v10

    goto :goto_0

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
