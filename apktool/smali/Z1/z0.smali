.class public final LZ1/z0;
.super LZ1/Y;
.source "SourceFile"


# static fields
.field public static final h:LZ1/z0;


# instance fields
.field public final transient f:[Ljava/lang/Object;

.field public final transient g:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LZ1/z0;

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Object;

    invoke-direct {v0, v2, v1}, LZ1/z0;-><init>([Ljava/lang/Object;I)V

    sput-object v0, LZ1/z0;->h:LZ1/z0;

    return-void
.end method

.method public constructor <init>([Ljava/lang/Object;I)V
    .locals 0

    invoke-direct {p0}, Ljava/util/AbstractCollection;-><init>()V

    iput-object p1, p0, LZ1/z0;->f:[Ljava/lang/Object;

    iput p2, p0, LZ1/z0;->g:I

    return-void
.end method


# virtual methods
.method public final g([Ljava/lang/Object;I)I
    .locals 3

    iget-object v0, p0, LZ1/z0;->f:[Ljava/lang/Object;

    const/4 v1, 0x0

    iget v2, p0, LZ1/z0;->g:I

    invoke-static {v0, v1, p1, p2, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    add-int/2addr p2, v2

    return p2
.end method

.method public final get(I)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LZ1/z0;->g:I

    invoke-static {p1, v0}, Landroid/support/v4/media/session/b;->x(II)V

    iget-object v0, p0, LZ1/z0;->f:[Ljava/lang/Object;

    aget-object p1, v0, p1

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p1
.end method

.method public final h()[Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LZ1/z0;->f:[Ljava/lang/Object;

    return-object v0
.end method

.method public final i()I
    .locals 1

    iget v0, p0, LZ1/z0;->g:I

    return v0
.end method

.method public final j()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final k()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final size()I
    .locals 1

    iget v0, p0, LZ1/z0;->g:I

    return v0
.end method
