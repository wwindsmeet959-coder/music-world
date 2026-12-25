.class public final LS0/c;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:LS0/t;

.field public final synthetic f:LD2/a;

.field public final synthetic g:LS0/x;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:LP0/k;


# direct methods
.method public constructor <init>(LS0/t;LD2/a;LS0/x;Ljava/lang/String;LP0/k;)V
    .locals 0

    iput-object p1, p0, LS0/c;->e:LS0/t;

    iput-object p2, p0, LS0/c;->f:LD2/a;

    iput-object p3, p0, LS0/c;->g:LS0/x;

    iput-object p4, p0, LS0/c;->h:Ljava/lang/String;

    iput-object p5, p0, LS0/c;->i:LP0/k;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, LS0/c;->f:LD2/a;

    iget-object v1, p0, LS0/c;->g:LS0/x;

    iget-object v2, p0, LS0/c;->e:LS0/t;

    iget-object v3, p0, LS0/c;->h:Ljava/lang/String;

    iget-object v4, p0, LS0/c;->i:LP0/k;

    invoke-virtual {v2, v0, v1, v3, v4}, LS0/t;->i(LD2/a;LS0/x;Ljava/lang/String;LP0/k;)V

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0
.end method
