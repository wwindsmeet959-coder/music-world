.class public final LS0/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls0/H;


# static fields
.field public static final a:LS0/j;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LS0/j;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LS0/j;->a:LS0/j;

    return-void
.end method


# virtual methods
.method public final e(Ls0/J;Ljava/util/List;J)Ls0/I;
    .locals 6

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    sget-object v1, Lr2/u;->d:Lr2/u;

    const/4 v2, 0x0

    if-eqz v0, :cond_4

    const/4 v3, 0x1

    if-eq v0, v3, :cond_3

    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v3

    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v3

    move v4, v2

    :goto_0
    if-ge v4, v3, :cond_0

    invoke-interface {p2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ls0/G;

    invoke-interface {v5, p3, p4}, Ls0/G;->c(J)Ls0/Q;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_0
    invoke-static {v0}, Lr2/m;->t(Ljava/util/List;)I

    move-result p2

    if-ltz p2, :cond_2

    move p3, v2

    move p4, p3

    :goto_1
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ls0/Q;

    iget v4, v3, Ls0/Q;->d:I

    invoke-static {p3, v4}, Ljava/lang/Math;->max(II)I

    move-result p3

    iget v3, v3, Ls0/Q;->e:I

    invoke-static {p4, v3}, Ljava/lang/Math;->max(II)I

    move-result p4

    if-eq v2, p2, :cond_1

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_1
    move v2, p3

    goto :goto_2

    :cond_2
    move p4, v2

    :goto_2
    new-instance p2, LC/O;

    const/4 p3, 0x1

    invoke-direct {p2, p3, v0}, LC/O;-><init>(ILjava/util/ArrayList;)V

    invoke-interface {p1, v2, p4, v1, p2}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object p1

    goto :goto_3

    :cond_3
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ls0/G;

    invoke-interface {p2, p3, p4}, Ls0/G;->c(J)Ls0/Q;

    move-result-object p2

    iget p3, p2, Ls0/Q;->d:I

    iget p4, p2, Ls0/Q;->e:I

    new-instance v0, LB/h;

    const/4 v2, 0x2

    invoke-direct {v0, p2, v2}, LB/h;-><init>(Ls0/Q;I)V

    invoke-interface {p1, p3, p4, v1, v0}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object p1

    goto :goto_3

    :cond_4
    sget-object p2, LS0/e;->i:LS0/e;

    invoke-interface {p1, v2, v2, v1, p2}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object p1

    :goto_3
    return-object p1
.end method
