.class public final LN2/j;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:LN2/l;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:I


# direct methods
.method public constructor <init>(LN2/l;Ljava/lang/String;I)V
    .locals 0

    iput-object p1, p0, LN2/j;->e:LN2/l;

    iput-object p2, p0, LN2/j;->f:Ljava/lang/String;

    iput p3, p0, LN2/j;->g:I

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, LN2/j;->e:LN2/l;

    iget-object v1, p0, LN2/j;->f:Ljava/lang/String;

    iget v2, p0, LN2/j;->g:I

    invoke-virtual {v0, v2, v1}, LN2/l;->b(ILjava/lang/String;)LN2/i;

    move-result-object v0

    return-object v0
.end method
