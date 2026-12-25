.class public final LZ1/V;
.super LZ1/S;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x4

    invoke-direct {p0, v0}, LZ1/S;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;)LZ1/S;
    .locals 0

    invoke-virtual {p0, p1}, LZ1/S;->a(Ljava/lang/Object;)V

    return-object p0
.end method

.method public final h()LZ1/z0;
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, LZ1/S;->c:Z

    iget-object v0, p0, LZ1/S;->a:[Ljava/lang/Object;

    iget v1, p0, LZ1/S;->b:I

    invoke-static {v0, v1}, LZ1/Y;->m([Ljava/lang/Object;I)LZ1/z0;

    move-result-object v0

    return-object v0
.end method
