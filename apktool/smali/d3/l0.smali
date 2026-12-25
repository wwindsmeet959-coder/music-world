.class public final Ld3/l0;
.super Ld3/S;
.source "SourceFile"


# static fields
.field public static final c:Ld3/l0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ld3/l0;

    sget-object v1, Ld3/m0;->a:Ld3/m0;

    invoke-direct {v0, v1}, Ld3/S;-><init>(Lkotlinx/serialization/KSerializer;)V

    sput-object v0, Ld3/l0;->c:Ld3/l0;

    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)I
    .locals 1

    check-cast p1, Lq2/x;

    iget-object p1, p1, Lq2/x;->d:[S

    const-string v0, "$this$collectionSize"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    array-length p1, p1

    return p1
.end method

.method public final f(Lc3/a;ILjava/lang/Object;Z)V
    .locals 1

    check-cast p3, Ld3/k0;

    const-string p4, "builder"

    invoke-static {p4, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p4, p0, Ld3/S;->b:Ld3/Q;

    invoke-interface {p1, p4, p2}, Lc3/a;->l(Ld3/Q;I)Lkotlinx/serialization/encoding/Decoder;

    move-result-object p1

    invoke-interface {p1}, Lkotlinx/serialization/encoding/Decoder;->y()S

    move-result p1

    invoke-static {p3}, Ld3/P;->c(Ld3/P;)V

    iget-object p2, p3, Ld3/k0;->a:[S

    iget p4, p3, Ld3/k0;->b:I

    add-int/lit8 v0, p4, 0x1

    iput v0, p3, Ld3/k0;->b:I

    aput-short p1, p2, p4

    return-void
.end method

.method public final g(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lq2/x;

    iget-object p1, p1, Lq2/x;->d:[S

    const-string v0, "$this$toBuilder"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Ld3/k0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object p1, v0, Ld3/k0;->a:[S

    array-length p1, p1

    iput p1, v0, Ld3/k0;->b:I

    const/16 p1, 0xa

    invoke-virtual {v0, p1}, Ld3/k0;->b(I)V

    return-object v0
.end method

.method public final j()Ljava/lang/Object;
    .locals 2

    const/4 v0, 0x0

    new-array v0, v0, [S

    new-instance v1, Lq2/x;

    invoke-direct {v1, v0}, Lq2/x;-><init>([S)V

    return-object v1
.end method

.method public final k(Lc3/b;Ljava/lang/Object;I)V
    .locals 3

    check-cast p2, Lq2/x;

    iget-object p2, p2, Lq2/x;->d:[S

    const-string v0, "encoder"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p3, :cond_0

    move-object v1, p1

    check-cast v1, Lf3/r;

    iget-object v2, p0, Ld3/S;->b:Ld3/Q;

    invoke-virtual {v1, v2, v0}, Lf3/r;->v(Ld3/Q;I)Lkotlinx/serialization/encoding/Encoder;

    move-result-object v1

    aget-short v2, p2, v0

    invoke-interface {v1, v2}, Lkotlinx/serialization/encoding/Encoder;->f(S)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method
