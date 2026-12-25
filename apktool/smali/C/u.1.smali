.class public final LC/u;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:LC/o;

.field public final synthetic f:I


# direct methods
.method public constructor <init>(LC/o;I)V
    .locals 0

    iput-object p1, p0, LC/u;->e:LC/o;

    iput p2, p0, LC/u;->f:I

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, LC/u;->e:LC/o;

    iget-object v0, v0, LC/o;->e:Ljava/lang/Object;

    check-cast v0, LD0/G;

    iget v1, p0, LC/u;->f:I

    invoke-virtual {v0, v1}, LD0/G;->e(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method
