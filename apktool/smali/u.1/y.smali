.class public final Lu/y;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:I


# direct methods
.method public constructor <init>(II)V
    .locals 0

    iput p1, p0, Lu/y;->e:I

    iput p2, p0, Lu/y;->f:I

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    new-instance v0, Lu/w;

    iget v1, p0, Lu/y;->e:I

    iget v2, p0, Lu/y;->f:I

    invoke-direct {v0, v1, v2}, Lu/w;-><init>(II)V

    return-object v0
.end method
