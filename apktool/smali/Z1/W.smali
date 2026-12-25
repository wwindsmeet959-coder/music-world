.class public final LZ1/W;
.super LZ1/a;
.source "SourceFile"


# instance fields
.field public final f:LZ1/Y;


# direct methods
.method public constructor <init>(ILZ1/Y;)V
    .locals 1

    invoke-virtual {p2}, Ljava/util/AbstractCollection;->size()I

    move-result v0

    invoke-direct {p0, v0, p1}, LZ1/a;-><init>(II)V

    iput-object p2, p0, LZ1/W;->f:LZ1/Y;

    return-void
.end method


# virtual methods
.method public final a(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LZ1/W;->f:LZ1/Y;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
