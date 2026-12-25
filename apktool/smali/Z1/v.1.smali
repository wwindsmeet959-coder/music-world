.class public final LZ1/v;
.super LZ1/b;
.source "SourceFile"


# instance fields
.field public final transient j:I


# direct methods
.method public constructor <init>()V
    .locals 2

    const/16 v0, 0xc

    invoke-static {v0}, LZ1/D;->a(I)LZ1/D;

    move-result-object v0

    invoke-direct {p0, v0}, LZ1/q;-><init>(Ljava/util/Map;)V

    const/4 v0, 0x3

    const-string v1, "expectedValuesPerKey"

    invoke-static {v0, v1}, LZ1/y;->b(ILjava/lang/String;)V

    iput v0, p0, LZ1/v;->j:I

    return-void
.end method


# virtual methods
.method public final h()Ljava/util/Collection;
    .locals 2

    new-instance v0, Ljava/util/ArrayList;

    iget v1, p0, LZ1/v;->j:I

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    return-object v0
.end method
