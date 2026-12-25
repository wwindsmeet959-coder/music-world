.class public final Ld3/u;
.super Ld3/S;
.source "SourceFile"


# static fields
.field public static final c:Ld3/u;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ld3/u;

    sget-object v1, Ld3/v;->a:Ld3/v;

    invoke-direct {v0, v1}, Ld3/S;-><init>(Lkotlinx/serialization/KSerializer;)V

    sput-object v0, Ld3/u;->c:Ld3/u;

    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)I
    .locals 1

    check-cast p1, [F

    const-string v0, "<this>"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    array-length p1, p1

    return p1
.end method

.method public final f(Lc3/a;ILjava/lang/Object;Z)V
    .locals 1

    check-cast p3, Ld3/t;

    const-string p4, "builder"

    invoke-static {p4, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p4, p0, Ld3/S;->b:Ld3/Q;

    invoke-interface {p1, p4, p2}, Lc3/a;->C(Lkotlinx/serialization/descriptors/SerialDescriptor;I)F

    move-result p1

    invoke-static {p3}, Ld3/P;->c(Ld3/P;)V

    iget-object p2, p3, Ld3/t;->a:[F

    iget p4, p3, Ld3/t;->b:I

    add-int/lit8 v0, p4, 0x1

    iput v0, p3, Ld3/t;->b:I

    aput p1, p2, p4

    return-void
.end method

.method public final g(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, [F

    const-string v0, "<this>"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Ld3/t;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object p1, v0, Ld3/t;->a:[F

    array-length p1, p1

    iput p1, v0, Ld3/t;->b:I

    const/16 p1, 0xa

    invoke-virtual {v0, p1}, Ld3/t;->b(I)V

    return-object v0
.end method

.method public final j()Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    new-array v0, v0, [F

    return-object v0
.end method

.method public final k(Lc3/b;Ljava/lang/Object;I)V
    .locals 4

    check-cast p2, [F

    const-string v0, "encoder"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "content"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p3, :cond_0

    aget v1, p2, v0

    move-object v2, p1

    check-cast v2, Lf3/r;

    iget-object v3, p0, Ld3/S;->b:Ld3/Q;

    invoke-virtual {v2, v3, v0, v1}, Lf3/r;->u(Lkotlinx/serialization/descriptors/SerialDescriptor;IF)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method
