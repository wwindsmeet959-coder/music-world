.class public final Lp/x0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    iput p1, p0, Lp/x0;->e:I

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    new-instance v0, Lp/C0;

    iget v1, p0, Lp/x0;->e:I

    invoke-direct {v0, v1}, Lp/C0;-><init>(I)V

    return-object v0
.end method
