.class public final Ld3/G;
.super Ld3/S;
.source "SourceFile"


# static fields
.field public static final c:Ld3/G;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ld3/G;

    sget-object v1, Ld3/H;->a:Ld3/H;

    invoke-direct {v0, v1}, Ld3/S;-><init>(Lkotlinx/serialization/KSerializer;)V

    sput-object v0, Ld3/G;->c:Ld3/G;

    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)I
    .locals 1

    check-cast p1, [J

    const-string v0, "<this>"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    array-length p1, p1

    return p1
.end method

.method public final f(Lc3/a;ILjava/lang/Object;Z)V
    .locals 2

    check-cast p3, Ld3/F;

    const-string p4, "builder"

    invoke-static {p4, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p4, p0, Ld3/S;->b:Ld3/Q;

    invoke-interface {p1, p4, p2}, Lc3/a;->o(Lkotlinx/serialization/descriptors/SerialDescriptor;I)J

    move-result-wide p1

    invoke-static {p3}, Ld3/P;->c(Ld3/P;)V

    iget-object p4, p3, Ld3/F;->a:[J

    iget v0, p3, Ld3/F;->b:I

    add-int/lit8 v1, v0, 0x1

    iput v1, p3, Ld3/F;->b:I

    aput-wide p1, p4, v0

    return-void
.end method

.method public final g(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, [J

    const-string v0, "<this>"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Ld3/F;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object p1, v0, Ld3/F;->a:[J

    array-length p1, p1

    iput p1, v0, Ld3/F;->b:I

    const/16 p1, 0xa

    invoke-virtual {v0, p1}, Ld3/F;->b(I)V

    return-object v0
.end method

.method public final j()Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    new-array v0, v0, [J

    return-object v0
.end method

.method public final k(Lc3/b;Ljava/lang/Object;I)V
    .locals 6

    check-cast p2, [J

    const-string v0, "encoder"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "content"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p3, :cond_0

    aget-wide v1, p2, v0

    move-object v3, p1

    check-cast v3, Lf3/r;

    const-string v4, "descriptor"

    iget-object v5, p0, Ld3/S;->b:Ld3/Q;

    invoke-static {v4, v5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v3, v5, v0}, Lf3/r;->t(Lkotlinx/serialization/descriptors/SerialDescriptor;I)V

    invoke-virtual {v3, v1, v2}, Lf3/r;->m(J)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method
