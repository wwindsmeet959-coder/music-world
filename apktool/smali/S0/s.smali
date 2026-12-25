.class public final LS0/s;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:LE2/v;

.field public final synthetic f:LS0/t;

.field public final synthetic g:LP0/i;

.field public final synthetic h:J

.field public final synthetic i:J


# direct methods
.method public constructor <init>(LE2/v;LS0/t;LP0/i;JJ)V
    .locals 0

    iput-object p1, p0, LS0/s;->e:LE2/v;

    iput-object p2, p0, LS0/s;->f:LS0/t;

    iput-object p3, p0, LS0/s;->g:LP0/i;

    iput-wide p4, p0, LS0/s;->h:J

    iput-wide p6, p0, LS0/s;->i:J

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, LS0/s;->f:LS0/t;

    invoke-virtual {v0}, LS0/t;->getPositionProvider()LS0/w;

    move-result-object v1

    invoke-virtual {v0}, LS0/t;->getParentLayoutDirection()LP0/k;

    move-result-object v5

    iget-wide v3, p0, LS0/s;->h:J

    iget-wide v6, p0, LS0/s;->i:J

    iget-object v2, p0, LS0/s;->g:LP0/i;

    invoke-interface/range {v1 .. v7}, LS0/w;->a(LP0/i;JLP0/k;J)J

    move-result-wide v0

    iget-object v2, p0, LS0/s;->e:LE2/v;

    iput-wide v0, v2, LE2/v;->d:J

    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0
.end method
