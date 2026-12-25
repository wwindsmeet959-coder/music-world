.class public final LZ1/X;
.super LZ1/Y;
.source "SourceFile"


# instance fields
.field public final transient f:I

.field public final transient g:I

.field public final synthetic h:LZ1/Y;


# direct methods
.method public constructor <init>(IILZ1/Y;)V
    .locals 0

    iput-object p3, p0, LZ1/X;->h:LZ1/Y;

    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    iput p1, p0, LZ1/X;->f:I

    iput p2, p0, LZ1/X;->g:I

    return-void
.end method


# virtual methods
.method public final get(I)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LZ1/X;->g:I

    invoke-static {p1, v0}, Landroid/support/v4/media/session/b;->x(II)V

    iget v0, p0, LZ1/X;->f:I

    add-int/2addr p1, v0

    iget-object v0, p0, LZ1/X;->h:LZ1/Y;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final h()[Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LZ1/X;->h:LZ1/Y;

    invoke-virtual {v0}, LZ1/T;->h()[Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final i()I
    .locals 2

    iget-object v0, p0, LZ1/X;->h:LZ1/Y;

    invoke-virtual {v0}, LZ1/T;->j()I

    move-result v0

    iget v1, p0, LZ1/X;->f:I

    add-int/2addr v0, v1

    iget v1, p0, LZ1/X;->g:I

    add-int/2addr v0, v1

    return v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LZ1/Y;->q(I)LZ1/W;

    move-result-object v0

    return-object v0
.end method

.method public final j()I
    .locals 2

    iget-object v0, p0, LZ1/X;->h:LZ1/Y;

    invoke-virtual {v0}, LZ1/T;->j()I

    move-result v0

    iget v1, p0, LZ1/X;->f:I

    add-int/2addr v0, v1

    return v0
.end method

.method public final k()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final listIterator()Ljava/util/ListIterator;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, LZ1/Y;->q(I)LZ1/W;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic listIterator(I)Ljava/util/ListIterator;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, LZ1/Y;->q(I)LZ1/W;

    move-result-object p1

    return-object p1
.end method

.method public final size()I
    .locals 1

    iget v0, p0, LZ1/X;->g:I

    return v0
.end method

.method public final bridge synthetic subList(II)Ljava/util/List;
    .locals 0

    invoke-virtual {p0, p1, p2}, LZ1/X;->w(II)LZ1/Y;

    move-result-object p1

    return-object p1
.end method

.method public final w(II)LZ1/Y;
    .locals 1

    iget v0, p0, LZ1/X;->g:I

    invoke-static {p1, p2, v0}, Landroid/support/v4/media/session/b;->A(III)V

    iget v0, p0, LZ1/X;->f:I

    add-int/2addr p1, v0

    add-int/2addr p2, v0

    iget-object v0, p0, LZ1/X;->h:LZ1/Y;

    invoke-virtual {v0, p1, p2}, LZ1/Y;->w(II)LZ1/Y;

    move-result-object p1

    return-object p1
.end method
